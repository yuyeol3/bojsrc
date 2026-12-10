with max_prices as (
    select category, max(price) as max_price
    from food_product fp
    where category in ('과자', '국', '김치', '식용유')
    group by category 
    order by max_price desc
)
select mp.category, mp.max_price, fp.product_name
from max_prices mp
left join food_product fp
    on mp.max_price = fp.price and mp.category = fp.category
;

