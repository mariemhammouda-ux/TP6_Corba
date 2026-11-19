# TP 6 – Application Banque avec CORBA

## 1. Présentation du projet

**Faculté des Sciences de Sfax**  
**Département d'informatique et des Communications**

- Année universitaire : 2026–2027
- Niveau : LSI 3
- Matière : Développement d'applications réparties

**Sujet :** Implémentation des communications Client-Serveur avec CORBA.

Ce TP consiste à développer une application bancaire distribuée en Java en utilisant le middleware CORBA (Common Object Request Broker Architecture).

L'application permet à un client de communiquer à distance avec un serveur qui gère les comptes bancaires.

## 2. Objectifs

Les objectifs de ce TP sont :

- Comprendre le fonctionnement de CORBA.
- Définir une interface distante avec IDL.
- Générer les classes Java à partir du fichier IDL.
- Implémenter un objet distant (Servant).
- Configurer le service d'annuaire JNDI.
- Établir une communication entre un client et un serveur.
- Tester les différentes opérations bancaires.

## 3. Environnement de développement

| Outil | Version / Technologie |
|---|---|
| Langage | Java |
| JDK | 1.8 |
| IDE | IntelliJ IDEA |
| Middleware | CORBA |
| Interface | IDL |
| Annuaire | JNDI / Naming Service |
| Gestion de versions | Git et GitHub |

## 4. Architecture du projet

Le projet est composé de deux parties principales :

### 4.1. Serveur (TP6_CorbaBanque_Server)

Le serveur contient la logique métier de l'application bancaire.

Il comprend :

- `Banque.idl` : définition de l'interface distante.
- `jndi.properties` : configuration de l'annuaire.
- `BanqueImpl.java` : implémentation des opérations bancaires.
- `BanqueServer.java` : initialisation de l'ORB, du POA et publication de l'objet distant.
- `corbaBanque/` : classes générées automatiquement à partir de l'IDL.

### 4.2. Client (TP6_CorbaBanque_Client)

Le client permet d'accéder aux services bancaires à distance.

Il comprend :

- `Banque.idl` : même interface que celle du serveur.
- `jndi.properties` : configuration de l'annuaire.
- `BanqueClient.java` : récupération de la référence distante et appel des méthodes.
- `corbaBanque/` : classes générées automatiquement à partir de l'IDL.

## 5. Définition de l'interface IDL

Le fichier `Banque.idl` définit le module `corbaBanque`, la structure `Compte`, le tableau `tabComptes` et l'interface distante `IBanqueRemote`.

Les méthodes déclarées sont :

| Méthode | Description |
|---|---|
| `creerCompte(cpte)` | Créer un compte bancaire. |
| `verser(mt, code)` | Verser une somme sur un compte. |
| `retirer(mt, code)` | Retirer une somme d'un compte. |
| `getCompte(code)` | Consulter un compte. |
| `getComptes()` | Consulter tous les comptes. |
| `conversion(mt)` | Convertir des euros en dinars tunisiens. |

### Compilation IDL

La génération des classes Java est effectuée avec la commande :

```bash
idlj -fall -v Banque.idl
```

Cette compilation génère les classes nécessaires à la communication CORBA, notamment les classes Helper, Holder, Stub et POA.

### Compilation des fichiers Java

**Serveur :**

```powershell
javac -cp "." corbaBanque\*.java
javac -cp "." service\BanqueImpl.java corbaServer\BanqueServer.java
```

**Client :**

```powershell
javac -cp "." corbaBanque\*.java corbaClient\BanqueClient.java
```

## 6. Implémentation du serveur

La classe `BanqueImpl` hérite de `IBanqueRemotePOA`.

Elle implémente les six méthodes de l'interface distante.

Les comptes sont stockés dans une collection `ArrayList<Compte>`.

Les principales opérations sont :

- Création d'un compte avec vérification de son existence.
- Versement avec vérification du montant.
- Retrait avec vérification du solde disponible.
- Recherche d'un compte par son code.
- Consultation de la liste des comptes.
- Conversion d'euros en dinars tunisiens.

La classe `BanqueServer` assure :

1. L'initialisation de l'ORB.
2. La récupération du RootPOA.
3. L'activation du POAManager.
4. La création du servant.
5. L'enregistrement de l'objet dans l'annuaire JNDI.
6. L'attente des requêtes des clients.

## 7. Implémentation du client

La classe `BanqueClient` permet de communiquer avec le serveur.

Elle effectue les opérations suivantes :

1. Récupération des propriétés JNDI.
2. Recherche de l'objet distant avec `lookup`.
3. Conversion de la référence avec `narrow` et `IBanqueRemoteHelper`.
4. Appel des méthodes distantes via le Stub.
5. Affichage des résultats des opérations.

## 8. Exécution de l'application

L'exécution doit respecter l'ordre suivant :

### Étape 1 : Démarrage du Naming Service

Dans une première fenêtre PowerShell, exécuter :

```powershell
& "C:\Program Files\Java\jdk1.8.0_202\bin\tnameserv.exe" -ORBInitialPort 900
```

**Capture d'écran : Naming Service**

![Naming Service](images/service.png)

Le service d'annuaire permet au client de retrouver l'objet distant enregistré par le serveur.

### Étape 2 : Démarrage du serveur

Dans une deuxième fenêtre PowerShell, accéder au dossier serveur :

```powershell
cd "C:\Users\msi\Desktop\MariemHammouda_LSI3_DevAppReparties\TP6\src\TP6_CorbaBanque_Server"
```

Lancer ensuite le serveur :

```powershell
& "C:\Program Files\Java\jdk1.8.0_202\bin\java.exe" -cp "." corbaServer.BanqueServer
```

**Capture d'écran : Serveur CORBA**

![Serveur CORBA](images/serveur.png)

Le serveur initialise l'ORB, active le POA et enregistre l'objet Banque dans l'annuaire.

### Étape 3 : Démarrage du client

Dans une troisième fenêtre PowerShell, accéder au dossier client :

```powershell
cd "C:\Users\msi\Desktop\MariemHammouda_LSI3_DevAppReparties\TP6\src\TP6_CorbaBanque_Client"
```

Lancer ensuite le client :

```powershell
& "C:\Program Files\Java\jdk1.8.0_202\bin\java.exe" -cp "." corbaClient.BanqueClient
```

**Capture d'écran : Client CORBA**

![Client CORBA](images/client.png)

Le client récupère la référence distante et effectue les différentes opérations bancaires.

## 9. Tests et résultats

Les tests effectués permettent de vérifier le fonctionnement des six méthodes distantes.

### Scénario de test

| Opération | Valeur |
|---|---:|
| Création du compte 1001 | 500 DT |
| Création du compte 1002 | 1200 DT |
| Versement sur 1001 | 200 DT |
| Retrait du compte 1001 | 100 DT |
| Solde final du compte 1001 | 600 DT |
| Solde final du compte 1002 | 1200 DT |
| Conversion de 100 € | 340 DT |

Le taux de conversion utilisé dans cette implémentation est de 1 € = 3,4 DT.

### Résultats obtenus

Les résultats suivants ont été obtenus lors de l'exécution du client :

```text
Connexion reussie !

--- Creation ---
Deux comptes crees.

--- Versement ---
200 DT verses.

--- Retrait ---
100 DT retires.

--- Consultation ---
Code : 1001
Solde : 600.0 DT

--- Tous les comptes ---
Code : 1001 | Solde : 600.0 DT
Code : 1002 | Solde : 1200.0 DT

--- Conversion ---
100 Euro = 340.0 DT
```



## 10. Conclusion

Ce TP nous a permis de mettre en pratique les concepts des applications réparties en utilisant CORBA et Java.

Nous avons appris à définir une interface distante avec IDL, à générer les classes nécessaires, à implémenter un objet distant et à configurer un service d'annuaire avec JNDI.
cd 
Nous avons également réalisé une communication Client-Serveur permettant d'effectuer différentes opérations bancaires à distance.

Cette activité nous a permis de mieux comprendre le rôle de l'ORB, du POA, du Servant, du Stub et du Naming Service dans une application distribuée.