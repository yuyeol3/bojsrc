select *, if(datediff(end_date+1, start_date) >= 30, '장기 대여', '단기 대여') as rent_type
from CAR_RENTAL_COMPANY_RENTAL_HISTORY
where start_date >= "2022-09-01" and start_date < "2022-10-01"
order by history_id desc
;