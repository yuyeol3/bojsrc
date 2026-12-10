select ugu.user_id, ugu.nickname, sum(ugb.price) as total_sales
from USED_GOODS_USER ugu
join USED_GOODS_BOARD ugb
    on ugb.writer_id = ugu.user_id
where status = 'DONE'
group by ugu.user_id, ugu.nickname
having sum(ugb.price) >= 700000
order by total_sales asc;