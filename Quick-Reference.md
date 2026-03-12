# ⚡ Travenor Project - Quick Reference Guide

**Everything you need to know in a glace.**

---

## 🔍 Naming Lookup Table

| Component | Name | Purpose |
|-----------|------|---------|
| **Super Folder** | `Travenor-Project` | Root directory |
| **Customer App** | `Travenor` | User-facing booking app |
| **Owner App** | `Travenor-Admin` | Owner/Manager app |
| **Package (Cust)** | `com.travenor.customer` | Customer app ID |
| **Package (Owner)** | `com.travenor.admin` | Admin app ID |
| **Database** | Firebase Firestore | Shared real-time DB |

---

## 🌳 Visual Directory Tree

```
Travenor-Project/
├── Travenor/                      # Customer App Project
│   ├── app/src/main/
│   │   ├── kotlin/com/travenor/customer/
│   │   │   ├── ui/                # Screens & Components
│   │   │   ├── viewmodel/         # State Logic
│   │   │   ├── data/              # Models & Repos
│   │   │   └── MainActivity.kt
│
├── Travenor-Admin/                # Owner App Project
│   ├── app/src/main/
│   │   ├── kotlin/com/travenor/admin/
│   │   │   ├── ui/
│   │   │   ├── viewmodel/
│   │   │   ├── data/
│   │   │   └── MainActivity.kt
│   │
├── Documentation/                 # Project Docs
│   ├── Project-Structure-Updated.md
│   ├── Travenor-Project-Setup.md
│   ├── Antigravity-Quick-Prompts.md
│   └── Quick-Reference.md
│
├── settings.gradle                # Root Config (Includes both apps)
├── build.gradle                   # Root Build
├── README.md                      # Documentation
└── .gitignore                     # Git Rules
```

---

## 🛠️ Step-by-Step Structure Creation

1. **Root Folder:** Create `Travenor-Project`
2. **Customer App:** Create/Move Android project to `Travenor` folder
3. **Owner App:** Create/Move Android project to `Travenor-Admin` folder
4. **Config:** Add `settings.gradle` to root:
   ```gradle
   include ':Travenor'
   include ':Travenor-Admin'
   ```
5. **Git:** Run `git init` in root

---

## 🔧 Git Setup Commands

```bash
# 1. Initialize Git in root
git init

# 2. Add files (respects .gitignore)
git add .

# 3. First commit
git commit -m "Initial project structure setup"

# 4. Feature commit example
git commit -m "feat: Add customer login screen"
```

---

## ✅ Pre-Development Checklist

- [ ] Folder names match exactly (`Travenor`, `Travenor-Admin`)
- [ ] `settings.gradle` includes both projects
- [ ] `google-services.json` present in BOTH `app` folders
- [ ] Dependencies added to both `build.gradle` files
- [ ] Internet permission added to `AndroidManifest.xml`

---

## 📖 Cheat Sheet Keywords

- **Active Location:** Feature in Owner app to go online
- **BookingRequest:** Shared data model for syncing
- **Real-time:** Use `addSnapshotListener` (No polling!)
- **MVVM:** Model-View-ViewModel architecture (Required)
- **StateFlow:** Use for reactive UI updates
