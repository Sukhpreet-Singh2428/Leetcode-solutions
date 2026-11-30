# Write your MySQL query statement below
select (select e.salary as SecondHighestSalary from Employee e group by e.salary order by e.salary DESC limit 1 offset 1) as SecondHighestSalary;