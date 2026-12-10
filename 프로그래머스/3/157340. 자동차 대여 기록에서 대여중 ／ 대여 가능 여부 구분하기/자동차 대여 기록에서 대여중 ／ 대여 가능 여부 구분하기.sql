# with avt as (
#     select car_id, 
#     case 
#         when start_date <= "2022-10-16" and end_date >= "2022-10-16" then 1
#         else 0
#     end as flag
#     from CAR_RENTAL_COMPANY_RENTAL_HISTORY
# )
# select car_id, if(sum(flag) > 0,'대여중', '대여 가능') as availability
# from avt
# group by car_id
# order by car_id desc;

select car_id, if(max(start_date <= "2022-10-16" and end_date >= "2022-10-16") = 1, '대여중', '대여 가능') as availability
from CAR_RENTAL_COMPANY_RENTAL_HISTORY
group by car_id
order by car_id desc;
