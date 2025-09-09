package ecommerce.pojos;

public class GetProductPojo {

    private ProductPojo data;
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ProductPojo getData() {
        return data;
    }

    public void setData(ProductPojo data) {
        this.data = data;
    }


}
