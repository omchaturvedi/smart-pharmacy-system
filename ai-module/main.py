import numpy as np
from flask import Flask, request, jsonify
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity

app = Flask(__name__)

# Predefined medicines database for similarity matching
MEDICINES = [
    {"id": 1, "name": "Paracetamol", "description": "fever headache body pain temperature muscle ache cold influenza pain reliever"},
    {"id": 2, "name": "Amoxicillin", "description": "bacterial infection sore throat ear infection strep throat cough throat irritation antibiotic"},
    {"id": 3, "name": "Cetirizine", "description": "allergy sneezing runny nose itching antihistamine hay fever watery eyes"},
    {"id": 4, "name": "Ibuprofen", "description": "pain inflammation headache muscle ache swelling joint pain toothache fever reducer"},
    {"id": 5, "name": "Metformin", "description": "diabetes blood sugar insulin high sugar levels type 2 diabetes"},
    {"id": 6, "name": "Omeprazole", "description": "acid reflux heartburn stomach ulcer gastric acid bloating indigestion"},
    {"id": 7, "name": "Atorvastatin", "description": "cholesterol lipid cardiovascular heart disease high cholesterol"},
    {"id": 8, "name": "Albuterol Inhaler", "description": "asthma shortness of breath wheezing breathing difficulty chest tightness coughing"}
]

@app.route('/predict', methods=['POST'])
def predict():
    data = request.get_json()
    if not data or 'symptoms' not in data:
        return jsonify({"error": "Symptoms input is required"}), 400

    symptoms_query = data['symptoms']

    # 1. Gather all documents (medicines descriptions)
    corpus = [med['description'] for med in MEDICINES]
    # Append the user query at the end
    corpus.append(symptoms_query)

    # 2. Compute TF-IDF
    vectorizer = TfidfVectorizer(stop_words='english')
    tfidf_matrix = vectorizer.fit_transform(corpus)

    # 3. Calculate Cosine Similarity between user query (last doc) and all medicines (first N docs)
    query_vector = tfidf_matrix[-1]
    medicines_vectors = tfidf_matrix[:-1]

    similarities = cosine_similarity(query_vector, medicines_vectors).flatten()

    # 4. Extract matching words/keywords for each medicine
    query_words = set(symptoms_query.lower().split())

    results = []
    for idx, score in enumerate(similarities):
        if score > 0.02:  # Similarity threshold
            med = MEDICINES[idx]
            # Find which medicine description keywords matched the user query words
            desc_words = set(med['description'].split())
            matched_keywords = list(query_words.intersection(desc_words))

            results.append({
                "medicineId": med['id'],
                "score": float(round(score, 4)),
                "matchedKeywords": matched_keywords if matched_keywords else ["related-symptom"]
            })

    # Sort by score descending
    results = sorted(results, key=lambda x: x['score'], reverse=True)

    return jsonify(results)

if __name__ == '__main__':
    # Listen on port 5000
    app.run(port=5000, debug=True)
