# TP11 - Application E-Commerce avec Spring Boot et Angular

Application complète de gestion de catégories et produits développée dans le cadre du TP11.

## 🏗️ Architecture

```
tp11 jee/
├── backend/                 # API REST Spring Boot
│   └── src/main/java/com/example/demo/
│       ├── entity/          # Entités JPA (Category, Product)
│       ├── repository/      # Repositories JPA
│       ├── service/         # Services métier
│       ├── controller/      # Controllers REST
│       └── config/          # Configuration CORS
└── ecommerce/               # Frontend Angular
    └── src/app/
        ├── models/          # Interfaces TypeScript
        ├── services/        # Services HTTP
        ├── categories/      # Composants catégories
        └── products/        # Composants produits
```

## 🚀 Technologies

### Backend
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **MySQL**
- **Lombok**

### Frontend
- **Angular 17**
- **TypeScript**
- **CSS3** avec gradients et animations

## 📋 Fonctionnalités

### Catégories
- ✅ Lister toutes les catégories
- ✅ Ajouter une catégorie
- ✅ Modifier une catégorie
- ✅ Supprimer une catégorie

### Produits
- ✅ Lister tous les produits
- ✅ Ajouter un produit avec sélection de catégorie
- ✅ Modifier un produit
- ✅ Supprimer un produit
- ✅ Afficher le prix en MAD

## 🔧 Installation

### Backend
```bash
cd backend
./mvnw spring-boot:run
```
> Le serveur démarre sur http://localhost:8080

### Frontend
```bash
cd ecommerce
npm install
ng serve
```
> L'application démarre sur http://localhost:4200

## 📝 API REST

### Categories
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /api/categories | Lister toutes les catégories |
| GET | /api/categories/{id} | Obtenir une catégorie |
| POST | /api/categories | Créer une catégorie |
| PUT | /api/categories/{id} | Modifier une catégorie |
| DELETE | /api/categories/{id} | Supprimer une catégorie |

### Products
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /api/products | Lister tous les produits |
| GET | /api/products/{id} | Obtenir un produit |
| GET | /api/products/category/{id} | Produits par catégorie |
| POST | /api/products | Créer un produit |
| PUT | /api/products/{id} | Modifier un produit |
| DELETE | /api/products/{id} | Supprimer un produit |

## 👤 Auteur

**KiAA Khalid**

## 📄 Licence

Ce projet est développé dans le cadre d'un TP académique.
