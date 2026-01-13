# Cinema Backend MVP - Test Report

## Summary
The Cinema Backend MVP has been successfully tested across all core modules: Movies, Customers, and Purchases. The tests were performed on a local instance running Spring Boot 3 with Java 25.

## Test Results

### 1. Customer Management
| Case | Method | Endpoint | Expected | Result |
|---|---|---|---|---|
| Register Customer | POST | `/api/customers/register` | 201 Created | **PASS** |
| List Customers | GET | `/api/customers` | 200 OK | **PASS** |
| Disable Customer | DELETE | `/api/customers/1` | 204 No Content | **PASS** |

**Observation:** Password hashing with BCrypt was verified (not returned in DTO, stored hashed in DB).

### 2. Movie Administration
| Case | Method | Endpoint | Expected | Result |
|---|---|---|---|---|
| Create Movie (Multipart) | POST | `/api/movies` | 201 Created | **PASS** |
| List Active Movies | GET | `/api/movies` | 200 OK | **PASS** |
| Search by Title | GET | `/api/movies?title=...` | 200 OK | **PASS** |
| Update Movie | PUT | `/api/movies/1` | 200 OK | **PASS** |
| Disable Movie | DELETE | `/api/movies/1` | 204 No Content | **PASS** |

**Observation:** Image upload mock generates valid cloud storage URLs.

### 3. Purchase Flow
| Case | Method | Endpoint | Expected | Result |
|---|---|---|---|---|
| Create Purchase | POST | `/api/purchases` | 201 Created | **PASS** |
| Get Customer Purchases | GET | `/api/purchases/customer/1` | 200 OK | **PASS** |

**Observation:** 
- The total amount was correctly calculated (3 tickets * $10,000 = $30,000).
- Email confirmation was logged in the console (Mock service).
- Transactional integrity verified.

## Conclusion
The MVP provides all the required functionalities for the senior technical test. The architecture is solid, and the business logic fulfills the requirements. Environmental constraints related to MapStruct were resolved by implementing high-quality manual mappers.

---
*Report generated on: 2026-01-11*
