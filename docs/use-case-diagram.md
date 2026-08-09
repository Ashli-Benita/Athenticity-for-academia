# Use Case Diagram

```mermaid
graph LR
    subgraph System Boundaries: Academic Authenticity Validator
        UC1((Upload Certificate))
        UC2((Extract Document Text))
        UC3((Verify Authenticity))
        UC4((View Verification Result))
        UC5((Sign In / Sign Up))
        UC6((View Verification History))
        UC7((Search & Filter Audits))
        UC8((Manage System Users))
        UC9((Delete Audit Logs))
    end

    Guest[Guest User / Verifier]
    Admin[Institutional Administrator]

    Guest --> UC1
    Guest --> UC3
    Guest --> UC4
    Guest --> UC5

    Admin --> UC5
    Admin --> UC1
    Admin --> UC3
    Admin --> UC4
    Admin --> UC6
    Admin --> UC7
    Admin --> UC8
    Admin --> UC9

    UC1 ..> UC2 : <<include>>
    UC3 ..> UC2 : <<include>>
```
