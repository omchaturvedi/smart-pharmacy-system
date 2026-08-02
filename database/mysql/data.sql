-- Seed data for Smart Pharmacy Recommendation System

-- Insert Users (Password is BCrypt hash of 'password123')
-- Hashed password: $2a$10$8.K3c1Yuel8Z1Z9N52JqfeQd.L/F/h/4v/iUaRcrI5jA2vL493nSy
INSERT INTO users (id, username, password, name, email, contact, role) VALUES
(1, 'john_doe', '$2a$10$8.K3c1Yuel8Z1Z9N52JqfeQd.L/F/h/4v/iUaRcrI5jA2vL493nSy', 'John Doe', 'john.doe@example.com', '+1234567890', 'PATIENT'),
(2, 'jane_pharmacist', '$2a$10$8.K3c1Yuel8Z1Z9N52JqfeQd.L/F/h/4v/iUaRcrI5jA2vL493nSy', 'Jane Smith', 'jane.smith@pharmacy.com', '+1987654321', 'PHARMACIST');

-- Insert Patient Specific details
INSERT INTO patients (id, age, gender, address) VALUES
(1, 30, 'MALE', '123 Main St, Downtown');

-- Insert Medicines
-- Note: Some require prescription (requires_prescription = true)
INSERT INTO medicines (id, name, composition, category, requires_prescription) VALUES
(1, 'Paracetamol', 'Acetaminophen 500mg', 'Analgesic / Antipyretic', FALSE),
(2, 'Amoxicillin', 'Amoxicillin Trihydrate 500mg', 'Antibiotic', TRUE),
(3, 'Cetirizine', 'Cetirizine Hydrochloride 10mg', 'Antihistamine', FALSE),
(4, 'Ibuprofen', 'Ibuprofen 400mg', 'NSAID (Painkiller)', FALSE),
(5, 'Metformin', 'Metformin Hydrochloride 850mg', 'Antidiabetic', TRUE),
(6, 'Omeprazole', 'Omeprazole 20mg', 'Proton Pump Inhibitor (Acid Reflux)', FALSE),
(7, 'Atorvastatin', 'Atorvastatin Calcium 10mg', 'Lipid-lowering (Cholesterol)', TRUE),
(8, 'Albuterol Inhaler', 'Albuterol Sulfate 90mcg', 'Bronchodilator (Asthma)', TRUE);

-- Insert Pharmacies
INSERT INTO pharmacies (id, name, location, delivery_time_estimate) VALUES
(1, 'City Care Pharmacy', 'Downtown Crossing', 15),
(2, 'Express Meds Pharmacy', 'Suburban Heights', 10),
(3, 'Wellness Hub Pharmacy', 'Uptown Square', 25);

-- Insert Pharmacist Specific details (Jane Smith works at City Care Pharmacy, id=1)
INSERT INTO pharmacists (id, license_number, pharmacy_id) VALUES
(2, 'PH-987654', 1);

-- Seed Stock and Prices for Medicines across different Pharmacies
-- Pharmacy 1 (City Care Pharmacy - Mid Price, Mid Delivery)
INSERT INTO pharmacy_medicine_price (pharmacy_id, medicine_id, price, stock_available) VALUES
(1, 1, 4.50, 100),
(1, 2, 12.00, 50),
(1, 3, 6.20, 80),
(1, 4, 5.00, 120),
(1, 5, 14.50, 40),
(1, 6, 8.90, 90),
(1, 7, 18.00, 30),
(1, 8, 22.50, 15);

-- Pharmacy 2 (Express Meds Pharmacy - High Price, Fastest Delivery)
INSERT INTO pharmacy_medicine_price (pharmacy_id, medicine_id, price, stock_available) VALUES
(2, 1, 5.50, 150),
(2, 2, 14.00, 30),
(2, 3, 7.50, 60),
(2, 4, 6.20, 100),
(2, 5, 16.00, 20),
(2, 6, 10.50, 70),
(2, 7, 21.00, 15),
(2, 8, 25.00, 10);

-- Pharmacy 3 (Wellness Hub Pharmacy - Cheapest Price, Slowest Delivery)
INSERT INTO pharmacy_medicine_price (pharmacy_id, medicine_id, price, stock_available) VALUES
(3, 1, 3.80, 200),
(3, 2, 10.50, 80),
(3, 3, 5.00, 150),
(3, 4, 4.00, 200),
(3, 5, 13.00, 100),
(3, 6, 7.50, 110),
(3, 7, 16.50, 50),
(3, 8, 19.80, 25);
