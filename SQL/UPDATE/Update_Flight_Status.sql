update flights
set status = 'Delayed'
where source_city in ('Chennai','Coimbatore') and status = 'Scheduled';