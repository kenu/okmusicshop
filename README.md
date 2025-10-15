# Music Store API

Spring Boot 3.x 기반의 RESTful API 프로젝트입니다.

## 기술 스택

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: 데이터 액세스 레이어
- **MySQL**: 데이터베이스
- **Gradle**: 빌드 도구
- **Lombok**: 보일러플레이트 코드 감소

## 프로젝트 구조

```
src/main/java/com/musicstore/
├── MusicStoreApiApplication.java  # 메인 애플리케이션
├── config/                        # 설정 클래스
│   └── WebConfig.java            # CORS 설정
├── controller/                    # REST 컨트롤러
│   ├── ArtistController.java
│   ├── AlbumController.java
│   ├── TrackController.java
│   └── CustomerController.java
├── service/                       # 비즈니스 로직
│   ├── ArtistService.java
│   ├── AlbumService.java
│   ├── TrackService.java
│   └── CustomerService.java
├── repository/                    # 데이터 액세스
│   ├── ArtistRepository.java
│   ├── AlbumRepository.java
│   ├── TrackRepository.java
│   └── CustomerRepository.java
├── entity/                        # JPA 엔티티
│   ├── Artist.java
│   ├── Album.java
│   ├── Track.java
│   ├── Customer.java
│   ├── Employee.java
│   ├── Invoice.java
│   ├── InvoiceLine.java
│   ├── Playlist.java
│   ├── PlaylistTrack.java
│   ├── Genre.java
│   └── MediaType.java
├── dto/                           # 데이터 전송 객체
│   ├── ArtistDto.java
│   ├── AlbumDto.java
│   ├── TrackDto.java
│   ├── CustomerDto.java
│   └── PlaylistDto.java
└── exception/                     # 예외 처리
    └── GlobalExceptionHandler.java
```

## 데이터베이스 설정

### Docker Compose로 MySQL 실행 (권장)

Docker Compose를 사용하여 MySQL을 간편하게 실행할 수 있습니다:

```bash
# MySQL 컨테이너 시작
docker-compose up -d

# 컨테이너 상태 확인
docker-compose ps

# 로그 확인
docker-compose logs -f mysql

# 컨테이너 중지
docker-compose down

# 컨테이너 중지 및 볼륨 삭제 (데이터 초기화)
docker-compose down -v
```

**기본 설정:**
- **Database**: musicstore
- **User**: musicstore_user
- **Password**: musicstore_pass
- **Root Password**: rootpassword
- **Port**: 3306

### MySQL 직접 설치 시

Docker를 사용하지 않는 경우, MySQL을 직접 설치하고 데이터베이스를 생성하세요:

```sql
CREATE DATABASE musicstore CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'musicstore_user'@'localhost' IDENTIFIED BY 'musicstore_pass';
GRANT ALL PRIVILEGES ON musicstore.* TO 'musicstore_user'@'localhost';
FLUSH PRIVILEGES;
```

그리고 `src/main/resources/application.yml` 파일에서 연결 정보를 수정하세요.

## 실행 방법

### 빠른 시작 (Quick Start)

```bash
# 1. MySQL 컨테이너 시작
docker-compose up -d

# 2. 애플리케이션 실행
./gradlew bootRun
```

애플리케이션은 `http://localhost:8080/api`에서 실행됩니다.

### 상세 실행 단계

#### 1. MySQL 시작

```bash
docker-compose up -d
```

#### 2. Gradle로 빌드 (선택사항)

```bash
./gradlew build
```

#### 3. 애플리케이션 실행

```bash
./gradlew bootRun
```

또는 JAR 파일로 실행:

```bash
java -jar build/libs/music-store-api-0.0.1-SNAPSHOT.jar
```

## API 엔드포인트

### Artists (아티스트)

- `GET /api/artists` - 모든 아티스트 조회
- `GET /api/artists/{id}` - 특정 아티스트 조회
- `GET /api/artists/search?name={name}` - 이름으로 아티스트 검색
- `POST /api/artists` - 아티스트 생성
- `PUT /api/artists/{id}` - 아티스트 수정
- `DELETE /api/artists/{id}` - 아티스트 삭제

### Albums (앨범)

- `GET /api/albums` - 모든 앨범 조회
- `GET /api/albums/{id}` - 특정 앨범 조회
- `GET /api/albums/artist/{artistId}` - 특정 아티스트의 앨범 조회
- `GET /api/albums/search?title={title}` - 제목으로 앨범 검색
- `POST /api/albums` - 앨범 생성
- `PUT /api/albums/{id}` - 앨범 수정
- `DELETE /api/albums/{id}` - 앨범 삭제

### Tracks (트랙)

- `GET /api/tracks` - 모든 트랙 조회
- `GET /api/tracks/{id}` - 특정 트랙 조회
- `GET /api/tracks/album/{albumId}` - 특정 앨범의 트랙 조회
- `GET /api/tracks/genre/{genreId}` - 특정 장르의 트랙 조회
- `GET /api/tracks/search?name={name}` - 이름으로 트랙 검색
- `DELETE /api/tracks/{id}` - 트랙 삭제

### Customers (고객)

- `GET /api/customers` - 모든 고객 조회
- `GET /api/customers/{id}` - 특정 고객 조회
- `GET /api/customers/email/{email}` - 이메일로 고객 조회
- `GET /api/customers/country/{country}` - 국가별 고객 조회
- `POST /api/customers` - 고객 생성
- `PUT /api/customers/{id}` - 고객 수정
- `DELETE /api/customers/{id}` - 고객 삭제

## API 테스트 예제

### 아티스트 생성

```bash
curl -X POST http://localhost:8080/api/artists \
  -H "Content-Type: application/json" \
  -d '{"name": "The Beatles"}'
```

### 앨범 생성

```bash
curl -X POST http://localhost:8080/api/albums \
  -H "Content-Type: application/json" \
  -d '{"title": "Abbey Road", "artistId": 1}'
```

### 모든 아티스트 조회

```bash
curl http://localhost:8080/api/artists
```

## 개발 환경 설정

### 프로파일 사용

개발 환경에서 실행:
```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
```

프로덕션 환경에서 실행:
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

## 주의사항

1. **데이터베이스 초기화**: 첫 실행 시 `spring.jpa.hibernate.ddl-auto=update` 설정으로 테이블이 자동 생성됩니다.
2. **프로덕션 환경**: 프로덕션에서는 `ddl-auto=validate`로 설정하여 스키마 변경을 방지하세요.
3. **비밀번호 관리**: 실제 환경에서는 환경 변수나 외부 설정 파일을 사용하여 비밀번호를 관리하세요.

## 라이선스

MIT License
