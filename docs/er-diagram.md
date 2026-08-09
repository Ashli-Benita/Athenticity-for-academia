# Entity-Relationship (ER) Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ CERTIFICATES : "owns"
    CERTIFICATES ||--o{ VERIFICATION_HISTORY : "audited by"
    UNIVERSITIES ||--o{ STUDENTS : "enrolls"
    ADMINS ||--o{ VERIFICATION_HISTORY : "reviews"

    STUDENTS {
        bigint id PK
        string student_name
        string register_number UK
        string department
        string degree
        string university
        int passing_year
        string email UK
        string phone
    }

    CERTIFICATES {
        bigint id PK
        string certificate_number UK
        bigint student_id FK
        date issue_date
        string certificate_type
        string status
    }

    VERIFICATION_HISTORY {
        bigint id PK
        bigint certificate_id FK
        string status
        double confidence_score
        timestamp verified_at
        string remarks
        string verifier_name
        string verifier_email
        string ip_address
    }

    UNIVERSITIES {
        bigint id PK
        string university_name UK
        string code UK
        string state
        string country
        string status
    }

    ADMINS {
        bigint id PK
        string username UK
        string email UK
        string password
        string role
    }
```
