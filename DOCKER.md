# Docker 사용 가이드

## Docker Compose 구성

이 프로젝트는 MySQL 8.0을 Docker 컨테이너로 실행하도록 구성되어 있습니다.

## 파일 구조

- `docker-compose.yml` - Docker Compose 설정 파일
- `init.sql` - MySQL 초기화 스크립트
- `.env.example` - 환경 변수 예제 파일

## 기본 명령어

### MySQL 컨테이너 시작

```bash
docker-compose up -d
```

`-d` 플래그는 백그라운드에서 실행합니다.

### 컨테이너 상태 확인

```bash
docker-compose ps
```

### 로그 확인

```bash
# 전체 로그 확인
docker-compose logs

# 실시간 로그 확인
docker-compose logs -f

# MySQL만 로그 확인
docker-compose logs -f mysql
```

### 컨테이너 중지

```bash
docker-compose stop
```

### 컨테이너 중지 및 삭제

```bash
docker-compose down
```

### 컨테이너 및 볼륨 삭제 (데이터 초기화)

```bash
docker-compose down -v
```

⚠️ **주의**: 이 명령은 모든 데이터를 삭제합니다!

## MySQL 접속

### Docker 컨테이너 내부에서 접속

```bash
docker exec -it musicstore-mysql mysql -u musicstore_user -p
```

비밀번호: `musicstore_pass`

### Root 계정으로 접속

```bash
docker exec -it musicstore-mysql mysql -u root -p
```

비밀번호: `rootpassword`

### 호스트에서 MySQL 클라이언트로 접속

```bash
mysql -h 127.0.0.1 -P 3306 -u musicstore_user -p musicstore
```

## 데이터베이스 설정

### 기본 설정값

| 항목 | 값 |
|------|-----|
| 컨테이너 이름 | musicstore-mysql |
| 데이터베이스 | musicstore |
| 사용자 | musicstore_user |
| 비밀번호 | musicstore_pass |
| Root 비밀번호 | rootpassword |
| 포트 | 3306 |
| 문자셋 | utf8mb4 |
| 콜레이션 | utf8mb4_unicode_ci |

### 설정 변경

`docker-compose.yml` 파일을 수정하여 설정을 변경할 수 있습니다:

```yaml
environment:
  MYSQL_ROOT_PASSWORD: your_root_password
  MYSQL_DATABASE: your_database_name
  MYSQL_USER: your_username
  MYSQL_PASSWORD: your_password
```

설정 변경 후 컨테이너를 재시작하세요:

```bash
docker-compose down
docker-compose up -d
```

## 데이터 영속성

MySQL 데이터는 Docker 볼륨에 저장되어 컨테이너를 재시작해도 유지됩니다.

### 볼륨 확인

```bash
docker volume ls | grep musicstore
```

### 볼륨 정보 확인

```bash
docker volume inspect backend_mysql_data
```

## 백업 및 복원

### 데이터베이스 백업

```bash
docker exec musicstore-mysql mysqldump -u root -prootpassword musicstore > backup.sql
```

### 데이터베이스 복원

```bash
docker exec -i musicstore-mysql mysql -u root -prootpassword musicstore < backup.sql
```

## 문제 해결

### 포트 충돌

이미 3306 포트를 사용 중인 경우, `docker-compose.yml`에서 포트를 변경하세요:

```yaml
ports:
  - "3307:3306"  # 호스트:컨테이너
```

그리고 `application.yml`의 URL도 변경하세요:

```yaml
url: jdbc:mysql://localhost:3307/musicstore
```

### 컨테이너가 시작되지 않는 경우

로그를 확인하세요:

```bash
docker-compose logs mysql
```

### 연결 오류

1. 컨테이너가 실행 중인지 확인:
   ```bash
   docker-compose ps
   ```

2. 헬스체크 상태 확인:
   ```bash
   docker inspect musicstore-mysql | grep -A 10 Health
   ```

3. 네트워크 연결 테스트:
   ```bash
   docker exec musicstore-mysql mysqladmin ping -h localhost -u root -prootpassword
   ```

## 프로덕션 환경

프로덕션 환경에서는 다음 사항을 고려하세요:

1. **강력한 비밀번호 사용**
2. **환경 변수로 비밀번호 관리**
3. **정기적인 백업 설정**
4. **볼륨 백업 전략 수립**
5. **모니터링 설정**

### 환경 변수 사용 예제

`.env` 파일 생성:

```bash
cp .env.example .env
```

`.env` 파일 수정 후 docker-compose.yml에서 참조:

```yaml
environment:
  MYSQL_ROOT_PASSWORD: ${MYSQL_ROOT_PASSWORD}
  MYSQL_DATABASE: ${MYSQL_DATABASE}
  MYSQL_USER: ${MYSQL_USER}
  MYSQL_PASSWORD: ${MYSQL_PASSWORD}
```
