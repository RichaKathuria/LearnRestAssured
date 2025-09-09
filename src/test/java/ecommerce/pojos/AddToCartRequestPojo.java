package ecommerce.pojos;

public class AddToCartRequestPojo {

    private String _id;

    public ProductPojo getProduct() {
        return product;
    }

    public void setProduct(ProductPojo product) {
        this.product = product;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    private ProductPojo product;
}
