# Atelier Vehicule_DTO_Validator_Keywords

## Question 1

Le DTO de requête représente ce que le client a le droit de saisir, le DTO de réponse ce que le serveur expose.
- L'id est généré par la base de données. L'accepter dans la requête permettrait au client de choisir un
  identifiant, voire d'écraser un véhicule existant (risque de « mass assignment »). Il est en revanche
  nécessaire dans la réponse pour identifier la ressource.
- Le statut est géré par le métier : à la création il est imposé à `Disponible` par le mapper
  (`@Mapping(constant = ...)`), puis il évolue selon les réservations et les maintenances. Le client ne doit pas
  le fixer ; il figure dans la réponse à titre d'information.

## Question 2

Les associations de `Vehicule` (agence, équipements) sont chargées à la demande (LAZY) : leur lecture nécessite
une session Hibernate ouverte, maintenue pendant la méthode `@Transactional` du service. Une fois sortie du service,
la session est fermée, et accéder à `vehicule.getAgence().getNom()` ou à `getEquipements()` dans le contrôleur
provoquerait une `LazyInitializationException`. Convertir dans le service garantit que le DTO est entièrement
construit pendant la transaction. C'est aussi cohérent avec l'architecture en couches : le contrôleur ne
manipule que des DTO, jamais des entités.

## Question 3

- Séparation des responsabilités : la validation porte sur les données reçues de l'API, alors que l'entité
  représente l'état persistant du modèle.
- L'entité contient des champs non saisis par le client (id, statut, agence, réservations, maintenances) :
  un `@NotNull` y poserait problème à la création (l'id est null).
- Les règles peuvent varier selon le cas d'usage (création, modification) : un DTO par cas évite de toucher à l'entité.
- Avec `@Valid`, la requête invalide est rejetée dès le contrôleur (400 avec message clair), avant le service et la base.
- On évite de coupler le modèle de persistance au format de l'API.
