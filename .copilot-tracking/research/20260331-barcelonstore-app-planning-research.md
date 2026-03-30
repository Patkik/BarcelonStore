<!-- markdownlint-disable-file -->

# Task Research Notes: BarcelonStore App Planning (Final Target)

## Research Executed

### File Analysis

- `techstack.txt`: Confirmed target relies on Java-based Clean Architecture, MVVM, XML ViewBinding, and LiveData.
- `UX.txt`: UI requirements for Cashier (Mobile POS View) and Owner (Live Dashboard).
- `workflow.txt`: 4 core pillars: Inventory Management, Checkout/Payment, Receipt Generation/Communication, and Business BI reporting.

### Internal Analysis

- **Design Pattern Images**: Confirmed user intent to strictly follow the provided UI designs: a high-contrast dual-theme approach featuring Dark Mode with neon accents for Authentication/Onboarding, and Light/Colorful layouts for main structural dashboards.

### Project Conventions

- Standards referenced: Clean Architecture, MVVM.
- Instructions followed: User explicitly confirmed **Java** as the primary language, exact adoption of the dual-theme design, and authorized the scaffolding plan for the Domain layer.

## Key Discoveries

### Project Structure (Java Clean Architecture)

To support the requested scaffolding, the directories will be organized as follows:
- `domain/` (Core pure Java logic)
  - `models/`: SackItem, SaleTransaction, Receipt
  - `usecases/`: ProcessCheckoutUseCase, DeductInventoryUseCase, GenerateReceiptUseCase, SendLowStockAlertUseCase
  - `repositories/`: Repository Interfaces definition
- `data/` (Data sources & integrations)
  - `local/`: Room DAOs, SQLite entities
  - `remote/`: Firebase Realtime DB sync
  - `api/`: Pusher (Channels/Beams), PayMongo, Cloudinary connections
  - `repositories_impl/`: Implementations of domain repository interfaces
- `presentation/` (UI Layer)
  - `ui/`: Fragments/Activities using XML Layouts and ViewBinding
  - `viewmodels/`: Android ViewModels utilizing LiveData
  - `theme/`: Global style definitions for the neon dark and colorful light themes

### Implementation Patterns

1. **Java MVVM with LiveData**: Standard Android architecture for Java, ensuring reactive UI updates when database states change.
2. **Event-Driven UI**: Pusher WebSockets triggers live updates out of Firebase.
3. **Hardware Decoupling**: Receipt printing and QR codes abstracted via Domain UseCases.

### Configuration Examples

```groovy
// build.gradle structure mapping for Java setup
android {
    buildFeatures {
        viewBinding true
    }
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }
}
```

## Recommended Approach

Adopt **Java, XML ViewBinding, and LiveData integrated with Clean Architecture**. The application will feature a strict separation of concerns into Domain, Data, and Presentation layers. The UI will faithfully replicate the provided image designs (Dark Auth, Colorful Dashboards) leveraging Android Material Components.

## Implementation Guidance

- **Objectives**: Set up the initial Domain layer scaffold and define foundational models.
- **Key Tasks**: 
  1. Generate the package structure (domain, data, presentation).
  2. Create standard Java POJOs for SackItem, SaleTransaction, and Receipt in domain/models.
  3. Skeleton out the Use Case Java Classes mapped to critical functions.
- **Dependencies**: AndroidX, Material Design Components, Room (Java variant), Pusher SDK, LiveData.
- **Success Criteria**: Domain package structure is successfully built, containing models and usecase interfaces independent of the Android framework.
