package ecommerce.pojos;

public class GetOrderDataPojo {

    /**
     "_id": "68bfb9b3f669d6cb0abda2e8",
     "orderById": "68bd9492f669d6cb0ab9c8a4",
     "orderBy": "rk.richakathuria@gmail.com",
     "productOrderedId": "68a961459320a140fe1ca57a",
     "productName": "ZARA COAT 3",
     "country": "India",
     "productDescription": "Apple phone",
     "productImage": "https://rahulshettyacademy.com/api/ecom/uploads/productImage_1650649434146.jpeg",
     "orderPrice": "11500",
     "__v": 0
     */

    private String _id;
    private String orderById;
    private String orderBy;
    private String productOrderedId;
    private String productName;
    private String country;
    private String productDescription;
    private String productImage;
    private String orderPrice;
    private int __v;

    public int get__v() {
        return __v;
    }

    public void set__v(int __v) {
        this.__v = __v;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public String getOrderById() {
        return orderById;
    }

    public void setOrderById(String orderById) {
        this.orderById = orderById;
    }

    public String getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(String orderPrice) {
        this.orderPrice = orderPrice;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductOrderedId() {
        return productOrderedId;
    }

    public void setProductOrderedId(String productOrderedId) {
        this.productOrderedId = productOrderedId;
    }
}
