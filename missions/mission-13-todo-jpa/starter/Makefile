.PHONY: up up-mysql down ps logs shell test bootrun clean

up:
	docker compose --env-file .env up -d

up-mysql:
	docker compose --env-file .env -f docker-compose.yml -f docker-compose.mysql.yml up -d

down:
	docker compose down

ps:
	docker compose ps

logs:
	docker compose logs -f

shell:
	docker compose exec app bash

test:
	docker compose --env-file .env up -d db app
	docker compose exec app bash -lc "gradle clean test jacocoTestReport --no-daemon"

test-mysql:
	docker compose --env-file .env -f docker-compose.yml -f docker-compose.mysql.yml up -d db app
	docker compose exec app bash -lc "gradle clean test jacocoTestReport --no-daemon"

bootrun:
	docker compose exec app bash -lc "gradle bootRun --no-daemon"

clean:
	docker compose exec app bash -lc "gradle clean --no-daemon"
