package com.pharmacy.service;

import com.pharmacy.dto.LoginRequest;
import com.pharmacy.dto.LoginResponse;
import com.pharmacy.dto.RegisterRequest;
import com.pharmacy.exception.BadRequestException;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.exception.UnauthorizedException;
import com.pharmacy.model.Patient;
import com.pharmacy.model.Pharmacist;
import com.pharmacy.model.Pharmacy;
import com.pharmacy.model.User;
import com.pharmacy.model.UserRole;
import com.pharmacy.repository.PatientRepository;
import com.pharmacy.repository.PharmacistRepository;
import com.pharmacy.repository.PharmacyRepository;
import com.pharmacy.repository.UserRepository;
import com.pharmacy.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PharmacistRepository pharmacistRepository;
    private final PharmacyRepository pharmacyRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository,
                            PatientRepository patientRepository,
                            PharmacistRepository pharmacistRepository,
                            PharmacyRepository pharmacyRepository,
                            PasswordEncoder passwordEncoder,
                            JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.pharmacistRepository = pharmacistRepository;
        this.pharmacyRepository = pharmacyRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public User registerUser(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        if (UserRole.PATIENT.name().equalsIgnoreCase(request.getRole())) {
            if (request.getAge() == null || request.getGender() == null || request.getAddress() == null) {
                throw new BadRequestException("Age, gender, and address are required for Patients");
            }
            Patient patient = new Patient(
                    request.getUsername(),
                    encodedPassword,
                    request.getName(),
                    request.getEmail(),
                    request.getContact(),
                    request.getAge(),
                    request.getGender().toUpperCase(),
                    request.getAddress()
            );
            return patientRepository.save(patient);

        } else if (UserRole.PHARMACIST.name().equalsIgnoreCase(request.getRole())) {
            if (request.getLicenseNumber() == null || request.getPharmacyId() == null) {
                throw new BadRequestException("License number and Pharmacy ID are required for Pharmacists");
            }
            Pharmacy pharmacy = pharmacyRepository.findById(request.getPharmacyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Pharmacy not found with ID: " + request.getPharmacyId()));

            Pharmacist pharmacist = new Pharmacist(
                    request.getUsername(),
                    encodedPassword,
                    request.getName(),
                    request.getEmail(),
                    request.getContact(),
                    request.getLicenseNumber(),
                    pharmacy
            );
            return pharmacistRepository.save(pharmacist);

        } else {
            throw new BadRequestException("Invalid role. Role must be PATIENT or PHARMACIST");
        }
    }

    @Override
    public LoginResponse loginUser(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new LoginResponse(token, user.getId(), user.getUsername(), user.getName(), user.getRole().name());
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
    }
}
