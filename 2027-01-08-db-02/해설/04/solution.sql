SELECT workshop_id,fee FROM workshops WHERE fee<(SELECT AVG(fee) FROM workshops) ORDER BY workshop_id;
