-- ==========================
-- USERS
-- password = password
-- ==========================

INSERT INTO app_user(username,password,role) VALUES ('admin','$2a$10$4voe9gwmWe.GKX3RL8xvcuwSiG0Y0YsrNq9kSPkQNXIfK3u5JvcFK','ADMIN');

INSERT INTO app_user(username,password,role) VALUES ('alessio','$2a$10$4voe9gwmWe.GKX3RL8xvcuwSiG0Y0YsrNq9kSPkQNXIfK3u5JvcFK','USER');





-- ==========================
-- FISHING SPOT
-- ==========================

INSERT INTO fishing_spot(name,location,sea_type,description,image) VALUES ('Scogliera del Romito','Livorno','Mare aperto','Zona famosa per spigole e predatori.','romito.png');

INSERT INTO fishing_spot(name,location,sea_type,description,image) VALUES ('Isola d''Elba','Toscana','Fondale roccioso','Spot ideale per pesca dalla barca.','elba.png');

INSERT INTO fishing_spot(name,location,sea_type,description,image) VALUES ('Argentario','Grosseto','Mare profondo','Fondali profondi e ricchi.','argentario.png');





-- ==========================
-- FISHERMAN
-- ==========================

INSERT INTO fisherman(first_name,last_name,nickname,experience_years) VALUES ('Marco','Rossi','SeaHunter',12);

INSERT INTO fisherman(first_name,last_name,nickname,experience_years) VALUES ('Luca','Bianchi','BlueFish',7);

INSERT INTO fisherman(first_name,last_name,nickname,experience_years) VALUES ('Alessio','Marino','DeepMaster',15);





-- ==========================
-- SPECIES
-- ==========================

INSERT INTO fish_species(name,scientific_name,minimum_size,description,image) VALUES ('Spigola','Dicentrarchus labrax',25,'Predatore costiero molto diffuso.','spigola.png');

INSERT INTO fish_species(name,scientific_name,minimum_size,description,image) VALUES ('Orata','Sparus aurata',20,'Pesce pregiato del Mediterraneo.','orata.png');

INSERT INTO fish_species(name,scientific_name,minimum_size,description,image) VALUES ('Ricciola','Seriola dumerili',60,'Grande predatore pelagico.','ricciola.png');

INSERT INTO fish_species(name,scientific_name,minimum_size,description,image) VALUES ('Dentice','Dentex dentex',30,'Predatore dei fondali rocciosi.','dentice.png');





-- ==========================
-- COMPETITIONS
-- ==========================

INSERT INTO competition(name,date,description,spot_id) VALUES ('Trofeo Costa Tirrenica','2026-07-10','Gara dedicata ai predatori costieri',1);

INSERT INTO competition(name,date,description,spot_id) VALUES ('Big Fish Challenge','2026-08-20','Competizione alla ricerca del pesce più grande',2);

INSERT INTO competition(name,date,description,spot_id) VALUES ('Elba Fishing Cup','2026-09-15','Competizione sportiva nelle acque dell Elba',2);





-- ==========================
-- MANY TO MANY
-- ==========================

INSERT INTO competition_fisherman(competition_id,fisherman_id) VALUES (1,1);

INSERT INTO competition_fisherman(competition_id,fisherman_id) VALUES (1,2);

INSERT INTO competition_fisherman(competition_id,fisherman_id) VALUES (2,3);

INSERT INTO competition_fisherman(competition_id,fisherman_id) VALUES (3,1);

INSERT INTO competition_fisherman(competition_id,fisherman_id) VALUES (3,3);





-- ==========================
-- CATCH
-- ==========================

INSERT INTO catch(weight,length,catch_date,fisherman_id,species_id,competition_id) VALUES (4.5,72,CURRENT_TIMESTAMP,1,1,1);

INSERT INTO catch(weight,length,catch_date,fisherman_id,species_id,competition_id) VALUES (2.8,55,CURRENT_TIMESTAMP,2,2,1);

INSERT INTO catch(weight,length,catch_date,fisherman_id,species_id,competition_id) VALUES (15.4,130,CURRENT_TIMESTAMP,3,3,2);

INSERT INTO catch(weight,length,catch_date,fisherman_id,species_id,competition_id) VALUES (6.2,80,CURRENT_TIMESTAMP,1,4,3);