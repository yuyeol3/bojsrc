-- 코드를 입력하세요
select a.author_id, a.author_name, b.category, sum(b.price * bs.sales) as sales
from author a
join book b on a.author_id = b.author_id
join book_sales bs on b.book_id = bs.book_id
where bs.sales_date >= "2022-01-01" and bs.sales_date < "2022-02-01"
group by a.author_id, a.author_name, b.category
order by a.author_id asc, b.category desc
;