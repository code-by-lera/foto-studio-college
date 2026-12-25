CREATE TABLE Client(
    id_client SERIAL PRIMARY KEY,
    nume_client VARCHAR(30),
    prenume_client VARCHAR(30),
    telefon VARCHAR(12),
    email VARCHAR(50),
    tip_persoana VARCHAR(10)
);

INSERT INTO Client(
    nume_client,
    prenume_client,
    telefon,
    email,
    tip_persoana
) VALUES
    ('Popescu','Ion','+37360123456','ion.popescu1@gmail.com','fizica'),
    ('Ionescu','Maria','+37360234567','maria.ionescu2@gmail.com','fizica'),
    ('Rusu','Andrei','+37360345678','andrei.rusu3@gmail.com','juridica'),
    ('Ceban','Elena','+37360456789','elena.ceban4@gmail.com','fizica'),
    ('Munteanu','Victor','+37360567890','victor.munteanu5@gmail.com','juridica'),
    ('Moraru','Ana','+37360678901','ana.moraru6@gmail.com','fizica'),
    ('Balan','Sergiu','+37360789012','sergiu.balan7@gmail.com','juridica'),
    ('Grosu','Irina','+37360890123','irina.grosu8@gmail.com','fizica'),
    ('Toma','Daniel','+37360901234','daniel.toma9@gmail.com','juridica'),
    ('Luca','Cristina','+37361012345','cristina.luca10@gmail.com','fizica'),
    ('Vicol','Mihai','+37361123456','mihai.vicol11@gmail.com','juridica'),
    ('Cojocaru','Alina','+37361234567','alina.cojocaru12@gmail.com','fizica'),
    ('Rotaru','Bogdan','+37361345678','bogdan.rotaru13@gmail.com','juridica'),
    ('Sandu','Diana','+37361456789','diana.sandu14@gmail.com','fizica'),
    ('Nistor','Paul','+37361567890','paul.nistor15@gmail.com','fizica'),
    ('Dragan','Larisa','+37361678901','larisa.dragan16@gmail.com','fizica'),
    ('Spinu','Alex','+37361789012','alex.spinu17@gmail.com','juridica'),
    ('Pascari','Natalia','+37361890123','natalia.pascari18@gmail.com','fizica'),
    ('Dumitru','Iulian','+37361901234','iulian.dumitru19@gmail.com','fizica'),
    ('Radu','Simona','+37362012345','simona.radu20@gmail.com','fizica'),
    ('Popa','George','+37362123456','george.popa21@gmail.com','juridica'),
    ('Bucur','Elena','+37362234567','elena.bucur22@gmail.com','fizica'),
    ('Filip','Marian','+37362345678','marian.filip23@gmail.com','fizica'),
    ('Cazacu','Oana','+37362456789','oana.cazacu24@gmail.com','fizica'),
    ('Enache','Florin','+37362567890','florin.enache25@gmail.com','fizica'),
    ('Neagu','Adriana','+37362678901','adriana.neagu26@gmail.com','fizica'),
    ('Barbu','Rares','+37362789012','rares.barbu27@gmail.com','juridica'),
    ('Stan','Bianca','+37362890123','bianca.stan28@gmail.com','fizica'),
    ('Ilie','Costin','+37362901234','costin.ilie29@gmail.com','fizica'),
    ('Mihalache','Teodora','+37363012345','teodora.mihalache30@gmail.com','fizica'),
    ('Voicu','Adrian','+37363123456','adrian.voicu31@gmail.com','juridica'),
    ('Marin','Raluca','+37363234567','raluca.marin32@gmail.com','fizica'),
    ('Dobre','Claudiu','+37363345678','claudiu.dobre33@gmail.com','juridica'),
    ('Petrescu','Monica','+37363456789','monica.petrescu34@gmail.com','fizica'),
    ('Georgescu','Vlad','+37363567890','vlad.georgescu35@gmail.com','juridica'),
    ('Matei','Camelia','+37363678901','camelia.matei36@gmail.com','fizica'),
    ('Oprea','Stefan','+37363789012','stefan.oprea37@gmail.com','juridica'),
    ('Dinu','Ioana','+37363890123','ioana.dinu38@gmail.com','fizica'),
    ('Anghel','Robert','+37363901234','robert.anghel39@gmail.com','juridica'),
    ('Costache','Denisa','+37364012345','denisa.costache40@gmail.com','fizica'),
    ('Preda','Laurentiu','+37364123456','laurentiu.preda41@gmail.com','fizica'),
    ('Tudor','Gabriela','+37364234567','gabriela.tudor42@gmail.com','fizica'),
    ('Sava','Emil','+37364345678','emil.sava43@gmail.com','juridica'),
    ('Nicolae','Paula','+37364456789','paula.nicolae44@gmail.com','fizica'),
    ('Florea','Ionut','+37364567890','ionut.florea45@gmail.com','juridica'),
    ('Morar','Alexandra','+37364678901','alexandra.morar46@gmail.com','fizica'),
    ('Lazar','Ciprian','+37364789012','ciprian.lazar47@gmail.com','fizica'),
    ('Serban','Mirela','+37364890123','mirela.serban48@gmail.com','fizica'),
    ('Avram','Silviu','+37364901234','silviu.avram49@gmail.com','fizica'),
    ('Chiriac','Laura','+37365012345','laura.chiriac50@gmail.com','fizica');

SELECT * FROM Client;

CREATE TABLE Angajat(
    id_angajat SERIAL PRIMARY KEY,
    nume_angajat VARCHAR(30),
    prenume_angajat VARCHAR(30),
    functie VARCHAR(20), 
    telefon VARCHAR(12),
    experienta INT
);

INSERT INTO Angajat(
    nume_angajat,
    prenume_angajat,
    functie,
    telefon,
    experienta
) VALUES
    ('Arhire','Dorin','fotograf','+37366111111',4),
    ('Bejan','Lilia','fotograf','+37366222222',6),
    ('Carp','Octavian','videograf','+37366333333',2),
    ('Donos','Tatiana','fotograf','+37366444444',5),
    ('Erhan','Vadim','fotograf','+37366555555',7),
    ('Frunza','Irina','videograf','+37366666666',3),
    ('Gaina','Ruslan','fotograf','+37366777777',8),
    ('Hincu','Aliona','fotograf','+37366888888',2),
    ('Iovu','Denis','videograf','+37366999999',4),
    ('Jardan','Cristina','fotograf','+37367011111',6),
    ('Koval','Nikita','fotograf','+37367122222',5),
    ('Leahu','Veronica','videograf','+37367233333',3),
    ('Melnic','Roman','fotograf','+37367344444',7),
    ('Nacu','Daria','videograf','+37367455555',1),
    ('Olaru','Serghei','videograf','+37367566666',4),
    ('Petrenco','Mirela','fotograf','+37367677777',6),
    ('Rata','Eduard','videograf','+37367788888',9),
    ('Sajin','Karina','videograf','+37367899999',2),
    ('Turcanu','Vasile','fotograf','+37367911111',5),
    ('Andronic','Sorin','videograf','+37368355555',8),
    ('Bivol','Larisa','videograf','+37368466666',1),
    ('Cebotari','Petru','fotograf','+37368577777',7),
    ('Darii','Elena','admin','+37368688888',4),
    ('Eremia','Gheorghe','admin','+37368799999',5),
    ('Fusu','Angela','admin','+37368811111',3),
    ('Gherman','Ilie','admin','+37368922222',6),
    ('Hangan','Dumitru','admin','+37369033333',2);

SELECT * FROM Angajat;

CREATE TABLE Inregistrari(
    id_inregistrare SERIAL PRIMARY KEY,
    id_client INT,
    data_programare DATE,
    pret_final DECIMAL(10,2),
    FOREIGN KEY (id_client) REFERENCES Client(id_client)
);

INSERT INTO Inregistrari(
    id_client,
    data_programare,
    pret_final
) VALUES
    -- IANUARIE
    (1,'2026-01-05',NULL),(2,'2026-01-08',NULL),(3,'2026-01-10',NULL),
    (4,'2026-01-12',NULL),(5,'2026-01-15',NULL),(6,'2026-01-18',NULL),
    (7,'2026-01-20',NULL),(8,'2026-01-22',NULL),

    -- FEBRUARIE
    (9,'2026-02-02',NULL),(10,'2026-02-05',NULL),(11,'2026-02-07',NULL),
    (12,'2026-02-10',NULL),(13,'2026-02-12',NULL),(14, '2026-02-15',NULL),
    (15,'2026-02-18',NULL),(16,'2026-02-20',NULL),

    -- MARTIE
    (17,'2026-03-01',NULL),(18,'2026-03-03',NULL),(19,'2026-03-05',NULL),
    (20,'2026-03-07',NULL),(21,'2026-03-10',NULL),(22,'2026-03-12',NULL),
    (23,'2026-03-15',NULL),(24,'2026-03-18',NULL),(25,'2026-03-20',NULL),
    (26,'2026-03-22',NULL),

    -- APRILIE
    (27,'2026-04-02',NULL),(28,'2026-04-04',NULL),(29,'2026-04-06',NULL),
    (30,'2026-04-08',NULL),(31,'2026-04-10',NULL),(32,'2026-04-12',NULL),
    (33,'2026-04-14',NULL),(34,'2026-04-16',NULL),(35,'2026-04-18',NULL),
    (36,'2026-04-20',NULL),

    -- MAI
    (37,'2026-05-01',NULL),(38,'2026-05-02',NULL),(39,'2026-05-03',NULL),
    (40,'2026-05-04',NULL),(41,'2026-05-05',NULL),(42,'2026-05-06',NULL),
    (43,'2026-05-07',NULL),(44,'2026-05-08',NULL),(45,'2026-05-09',NULL),
    (46,'2026-05-10',NULL),(47,'2026-05-11',NULL),(48,'2026-05-12',NULL),
    (49,'2026-05-13',NULL),(50,'2026-05-14',NULL),

    -- IUNIE
    (1,'2026-06-01',NULL),(2,'2026-06-03',NULL),(3,'2026-06-05',NULL),
    (4,'2026-06-07',NULL),(5,'2026-06-09',NULL),(6,'2026-06-11',NULL),
    (7,'2026-06-13',NULL),(8,'2026-06-15',NULL),(9,'2026-06-17',NULL),
    (10,'2026-06-19',NULL),

    -- IULIE
    (11,'2026-07-01',NULL),(12,'2026-07-03',NULL),(13,'2026-07-05',NULL),
    (14,'2026-07-07',NULL),(15,'2026-07-09',NULL),(16,'2026-07-11',NULL),
    (17,'2026-07-13',NULL),(18,'2026-07-15',NULL),(19,'2026-07-17',NULL),
    (20,'2026-07-19',NULL),

    -- AUGUST
    (21,'2026-08-01',NULL),(22,'2026-08-03',NULL),(23,'2026-08-05',NULL),
    (24,'2026-08-07',NULL),(25,'2026-08-09',NULL),(26,'2026-08-11',NULL),
    (27,'2026-08-13',NULL),(28,'2026-08-15',NULL),(29,'2026-08-17',NULL),
    (30,'2026-08-19',NULL),

    -- SEPTEMBRIE
    (31,'2026-09-01',NULL),(32,'2026-09-03',NULL),(33,'2026-09-05',NULL),
    (34,'2026-09-07',NULL),(35,'2026-09-09',NULL),(36,'2026-09-11',NULL),
    (37,'2026-09-13',NULL),(38,'2026-09-15',NULL),(39,'2026-09-17',NULL),
    (40,'2026-09-19',NULL),

    -- OCTOMBRIE
    (41,'2026-10-01',NULL),(42,'2026-10-03',NULL),(43,'2026-10-05',NULL),
    (44,'2026-10-07',NULL),(45,'2026-10-09',NULL),(46,'2026-10-11',NULL),
    (47,'2026-10-13',NULL),(48,'2026-10-15',NULL),(49,'2026-10-17',NULL),
    (50,'2026-10-19',NULL),

    -- NOIEMBRIE
    (1,'2026-11-01',NULL),(2,'2026-11-03',NULL),(3,'2026-11-05',NULL),
    (4,'2026-11-07',NULL),(5,'2026-11-09',NULL),(6,'2026-11-11',NULL),
    (7,'2026-11-13',NULL),(8,'2026-11-15',NULL),(9,'2026-11-17',NULL),
    (10,'2026-11-19',NULL),

    -- DECEMBRIE
    (11,'2026-12-01',NULL),(12,'2026-12-03',NULL),(13,'2026-12-05',NULL),
    (14,'2026-12-07',NULL),(15,'2026-12-09',NULL),(16,'2026-12-11',NULL),
    (17,'2026-12-13',NULL),(18,'2026-12-15',NULL),(19,'2026-12-17',NULL),
    (20,'2026-12-19',NULL);

SELECT * FROM Inregistrari;

CREATE TABLE Detalii_eveniment(
    id_inregistrare INT PRIMARY KEY,
    tip_eveniment VARCHAR(30), -- nunta, cumetrie, corporate
    id_fotograf INT NULL,
    id_videograf INT NULL,
    nr_ore INT,
    adresa VARCHAR(80),
    FOREIGN KEY (id_inregistrare) REFERENCES Inregistrari(id_inregistrare) ON DELETE CASCADE,
    FOREIGN KEY (id_fotograf) REFERENCES Angajat(id_angajat),
    FOREIGN KEY (id_videograf) REFERENCES Angajat(id_angajat)
);

INSERT INTO Detalii_eveniment(
    id_inregistrare,
    tip_eveniment,
    id_fotograf,
    id_videograf,
    nr_ore,
    adresa
) VALUES
    (1, 'Nunta', 1, 3, 12, 'Chisinau, str. Stefan cel Mare 10'),
    (7, 'Cumetrie', 2, NULL, 8, 'Chisinau, str. Decebal 22'),
    (9, 'Corporate', NULL, 9, 6, 'Chisinau, str. Albisoara 4'),
    (11, 'Nunta', 5, 12, 10, 'Balti, str. Independentei 15'),
    (12, 'Banchet', NULL, 14, 5, 'Chisinau, str. Mircea cel Batran 2'),
    (14, 'Nunta', 8, 15, 12, 'Ialoveni, str. Alexandru cel Bun 45'),
    (18, 'Cumetrie', 10, 17, 8, 'Chisinau, str. Calea Iesilor 11'),
    (19, 'Nunta', 11, 18, 14, 'Chisinau, str. Puskin 32'),
    (20, 'Corporate', 13, 20, 4, 'Chisinau, str. Petricani 88'),
    (21, 'Banchet', NULL, 21, 6, 'Orhei, str. Vasile Lupu 1'),
    (22, 'Nunta', 19, 3, 12, 'Chisinau, str. Ismail 58'),
    (26, 'Cumetrie', 22, 6, 7, 'Chisinau, str. Burebista 10'),
    (28, 'Nunta', 1, 9, 10, 'Chisinau, str. Moscova 14'),
    (30, 'Corporate', 2, 12, 5, 'Chisinau, str. Mihai Eminescu 5'),
    (32, 'Banchet', NULL, 14, 8, 'Chisinau, str. Alecu Russo 20'),
    (37, 'Nunta', 5, NULL, 1, 'Chisinau, str. Alba Iulia 75'),
    (38, 'Cumetrie', NULL, 17, 6, 'Cricova, str. Chisinaului 3'),
    (39, 'Nunta', 8, 18, 14, 'Chisinau, str. Nicolae Testemitanu 29'),
    (42, 'Corporate', 10, 20, 10, 'Chisinau, str. Tighina 49'),
    (43, 'Banchet', 11, NULL, 4, 'Chisinau, str. Armeneasca 12'),
    (44, 'Nunta', 1, 3, 8, 'Chisinau, str. Columna 102'),
    (46, 'Nunta', NULL, 3, 10, 'Chisinau, str. Mateevici 50'), 
    (47, 'Cumetrie', 16, 6, 8, 'Hincesti, str. Mihalcea Hincu 21'),
    (50, 'Corporate', NULL, 9, 5, 'Chisinau, str. Uzinelor 11'),
    (55, 'Banchet', 22, 12, 4, 'Chisinau, str. Grenoble 120'),
    (59, 'Nunta', 1, 14, 12, 'Chisinau, str. Mesager 5'),
    (60, 'Cumetrie', 2, 15, 8, 'Chisinau, str. Pelivan 30'),
    (63, 'Nunta', NULL, 17, 14, 'Chisinau, str. Docuceaev 2'),
    (66, 'Corporate', 5, 18, 6, 'Chisinau, str. Kiev 7'),
    (69, 'Banchet', 7, NULL, 5, 'Chisinau, str. Paris 14'),
    (71, 'Nunta', 8, 21, 12, 'Chisinau, str. Voluntarilor 18'),
    (72, 'Cumetrie', 10, 3, 9, 'Chisinau, str. Podul Inalt 1'),
    (78, 'Nunta', 11, 6, 11, 'Chisinau, str. Industrializarii 3'),
    (80, 'Corporate', NULL, 9, 8, 'Chisinau, str. Otovasca 15'),
    (83, 'Banchet', NULL, 12, 6, 'Chisinau, str. Vadul lui Voda 100'),
    (87, 'Nunta', NULL, 14, 13, 'Chisinau, str. Muncesti 271'),
    (90, 'Cumetrie', 22, 15, 7, 'Chisinau, str. Gradina Botanica 4'),
    (94, 'Nunta', 1, 17, 10, 'Chisinau, str. Salciilor 1'),
    (95, 'Corporate', 2, 18, 5, 'Chisinau, str. Valea Crucii 9'),
    (98, 'Banchet', 4, 20, 6, 'Chisinau, str. Cuza Voda 20');

CREATE TABLE Detalii_studio(
    id_inregistrare INT PRIMARY KEY,
    id_specialist INT, 
    tip_sala VARCHAR(50), 
    nr_ore INT,
    editare CHAR(2),
    FOREIGN KEY (id_inregistrare) REFERENCES Inregistrari(id_inregistrare) ON DELETE CASCADE,
    FOREIGN KEY (id_specialist) REFERENCES Angajat(id_angajat)
);

INSERT INTO Detalii_studio(
    id_inregistrare,
    id_specialist,
    tip_sala,
    nr_ore,
    editare
) VALUES
    (2, 5, 'Decorata sezon', 2, 'Da'),
    (3, 7, 'Simpla', 1, 'Da'),
    (5, 8, 'Decorata personalizat', 3, 'Nu'),
    (8, 10, 'Decorata sezon', 2, 'Da'),
    (10, 11, 'Simpla', 1, 'Da'),
    (17, 13, 'Decorata personalizat', 2, 'Da'),
    (23, 16, 'Decorata sezon', 2, 'Nu'),
    (25, 19, 'Simpla', 1, 'Da'),
    (29, 22, 'Decorata personalizat', 4, 'Da'),
    (31, 1, 'Decorata sezon', 2, 'Da'),
    (33, 2, 'Simpla', 1, 'Da'),
    (34, 4, 'Decorata personalizat', 2, 'Nu'),
    (36, 5, 'Decorata sezon', 1, 'Da'),
    (45, 7, 'Simpla', 2, 'Da'),
    (48, 8, 'Decorata personalizat', 3, 'Da'),
    (52, 10, 'Decorata sezon', 2, 'Da'),
    (53, 11, 'Simpla', 1, 'Nu'),
    (57, 13, 'Decorata personalizat', 2, 'Da'),
    (58, 16, 'Decorata sezon', 1, 'Da'),
    (62, 19, 'Simpla', 2, 'Da'),
    (65, 22, 'Decorata personalizat', 3, 'Da'),
    (68, 1, 'Decorata sezon', 2, 'Nu'),
    (75, 2, 'Simpla', 1, 'Da'),
    (77, 4, 'Decorata personalizat', 2, 'Da'),
    (85, 5, 'Decorata sezon', 1, 'Da'),
    (89, 7, 'Simpla', 2, 'Nu'),
    (91, 8, 'Decorata personalizat', 3, 'Da'),
    (92, 10, 'Decorata sezon', 2, 'Da'),
    (97, 11, 'Simpla', 1, 'Da'),
    (100, 13, 'Decorata personalizat', 2, 'Da');

CREATE TABLE Detalii_exterior(
    id_inregistrare INT PRIMARY KEY,
    id_specialist INT,
    adresa VARCHAR(80),
    nr_ore INT,
    editare CHAR(2),
    FOREIGN KEY (id_inregistrare) REFERENCES Inregistrari(id_inregistrare) ON DELETE CASCADE,
    FOREIGN KEY (id_specialist) REFERENCES Angajat(id_angajat)
);

INSERT INTO Detalii_exterior(
    id_inregistrare,
    id_specialist,
    adresa,
    nr_ore,
    editare
) VALUES
    (4, 1, 'Chisinau, str. Albisora 12', 2, 'Da'),
    (6, 2, 'Chisinau, str. Padurii 18', 3, 'Da'),
    (13, 4, 'Trebujeni, str. Mihai Eminescu 5', 5, 'Nu'),
    (15, 5, 'Chisinau, str. Alexei Mateevici 77', 2, 'Da'),
    (16, 7, 'Bulboaca, str. Dacia 1', 4, 'Da'),
    (24, 8, 'Ulmu, str. Codrilor 24', 6, 'Da'),
    (27, 10, 'Chisinau, str. Calea Iesilor 20', 2, 'Nu'),
    (35, 11, 'Chisinau, str. Veronica Micle 10', 1, 'Da'),
    (40, 13, 'Vatra, str. Lacului 3', 3, 'Da'),
    (41, 16, 'Chisinau, str. Miron Costin 5', 2, 'Da'),
    (49, 19, 'Glodeni, str. Libertatii 12', 8, 'Nu'),
    (51, 22, 'Chisinau, bd. Stefan cel Mare 1', 2, 'Da'),
    (54, 1, 'Chisinau, str. Trandafirilor 4', 2, 'Da'),
    (56, 2, 'Hincesti, str. Manuc Bey 2', 4, 'Da'),
    (61, 4, 'Chisinau, str. Mitropolit Varlaam 15', 1, 'Nu'),
    (64, 5, 'Chisinau, str. Alecu Russo 14', 2, 'Da'),
    (67, 7, 'Chisinau, str. Eugen Doga 3', 2, 'Da'),
    (70, 8, 'Chisinau, bd. Dacia 50', 3, 'Da'),
    (73, 10, 'Chisinau, str. Alexei Sciusev 102', 1, 'Nu'),
    (74, 11, 'Chisinau, str. Vlaicu Pircalab 45', 2, 'Da'),
    (76, 13, 'Chisinau, str. Calea Iesilor 11', 2, 'Da'),
    (79, 11, 'Chisinau, bd. Renasterii Nationale 7', 3, 'Da'),
    (81, 13, 'Chisinau, bd. Dacia 80', 2, 'Nu'),
    (82, 19, 'Molovata Noua, str. Nistreana 15', 5, 'Da'),
    (84, 16, 'Puhoi, str. Vinului 2', 4, 'Da'),
    (86, 22, 'Soroca, str. Cetatii 1', 6, 'Da'),
    (88, 22, 'Curchi, str. Manastirii 5', 3, 'Nu'),
    (93, 11, 'Balti, str. Independentei 24', 2, 'Da'),
    (96, 5, 'Costesti, str. Lacului 10', 4, 'Da'),
    (99, 22, 'Fautesti, str. Carierei 2', 3, 'Da');

SELECT * FROM Detalii_eveniment;
SELECT * FROM Detalii_studio;
SELECT * FROM Detalii_exterior;