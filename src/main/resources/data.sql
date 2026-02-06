-- Seed Data for Customer Service

-- 1. Customer Profile (Age 34)
-- Using ID 1001 to avoid PK conflicts with existing ID 1
INSERT INTO customers (
    customer_id,
    name,
    email,
    date_of_birth,
    gender,
    marital_status,
    occupation,
    city,
    created_at,
    updated_at
) VALUES (
    1001,
    'Test Customer',
    'test-customer@bank.com',
    '1990-01-01',
    'MALE',
    'MARRIED',
    'Engineer',
    'Tier1',
    NOW(),
    NOW()
) ON CONFLICT (customer_id) DO NOTHING;

-- 2. Financial Profile (Income 150k, Expenses 50k -> Savings 100k -> MaxPremium 30k)
-- We check if profile exists for this customer to avoid duplicates
INSERT INTO financial_profiles (
    customer_id,
    income,
    expenses
) 
SELECT 1001, 150000, 50000
WHERE NOT EXISTS (SELECT 1 FROM financial_profiles WHERE customer_id = 1001);

-- 3. Dependents (Parent -> Triggers Health Need +40)
INSERT INTO customer_dependents (
    customer_id,
    dependent_type,
    date_of_birth,
    gender,
    is_financially_dependent,
    created_at,
    updated_at
) 
SELECT 1001, 'PARENT', '1960-01-01', 'FEMALE', true, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM customer_dependents WHERE customer_id = 1001 AND dependent_type = 'PARENT');
