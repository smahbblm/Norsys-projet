-- Table User (classe parent)
CREATE TABLE "user" (
    id UUID PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    mot_de_passe TEXT NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Table Client (hérite de User)
CREATE TABLE client (
    id UUID PRIMARY KEY REFERENCES "user"(id)
    -- ajouter d'autres champs spécifiques au client si nécessaire
);

-- Table Administrateur (hérite de User)
CREATE TABLE administrateur (
    id UUID PRIMARY KEY REFERENCES "user"(id)
    -- ajouter d'autres champs spécifiques à l’administrateur si nécessaire
);

-- Table Prestataire
CREATE TABLE prestataire (
    id UUID PRIMARY KEY REFERENCES "user"(id),
    profession VARCHAR(100),
    description TEXT
    -- ajouter d’autres champs spécifiques au prestataire si besoin
);

-- Table Service
CREATE TABLE service (
    id UUID PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    description TEXT,
    prestataire_id UUID REFERENCES prestataire(id)
);

-- Table Disponibilité
CREATE TABLE disponibilite (
    id UUID PRIMARY KEY,
    jour DATE NOT NULL,
    heure_debut TIME NOT NULL,
    heure_fin TIME NOT NULL,
    prestataire_id UUID REFERENCES prestataire(id)
);

-- Table Rdv (Rendez-vous)
CREATE TABLE rdv (
    id UUID PRIMARY KEY,
    client_id UUID REFERENCES client(id),
    disponibilite_id UUID REFERENCES disponibilite(id),
    date_rdv DATE NOT NULL,
    statut VARCHAR(50) DEFAULT 'en_attente'
);

-- Table Avis
CREATE TABLE avis (
    id UUID PRIMARY KEY,
    note INT CHECK (note >= 1 AND note <= 5),
    commentaire TEXT,
    rdv_id UUID REFERENCES rdv(id)
);
