DROP TABLE IF EXISTS public.events;

--Scenario A
CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    payload VARCHAR(200000),
    field1 VARCHAR(100),
    field2 VARCHAR(100),
    field3 VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

--Scenario B

DROP TABLE IF EXISTS events;

CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    payload VARCHAR(200000),
    field1 VARCHAR(100),
    field2 VARCHAR(100),
    field3 VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_payload ON events(payload);

select * from public.events

select count(*) from public.events

DELETE FROM public.events