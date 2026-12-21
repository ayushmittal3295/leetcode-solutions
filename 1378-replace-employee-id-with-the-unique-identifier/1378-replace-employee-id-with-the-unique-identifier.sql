# Write your MySQL query statement below
SELECT n.unique_id,u.name
FROM Employees u
LEFT JOIN EmployeeUNI n
ON u.id=n.id;