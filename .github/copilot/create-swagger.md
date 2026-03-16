Use the sample-swagger.yml in the same folder as this instructions file and create a new swagger contract in yaml folder in parent folder. Following are the required apis -

POST
/api/sales/orders/v1/create/orders
Request body
list of qualifying Offers with fields
OfferCode, ProductCode, BasePrice, Calculated price, Discount Applied

Create Order calculated Tax and adds a field - calculated tax for each offer