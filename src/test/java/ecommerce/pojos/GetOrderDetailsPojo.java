package ecommerce.pojos;

public class GetOrderDetailsPojo {

    private String message;
    private GetOrderDataPojo data;

    public GetOrderDataPojo getData() {
        return data;
    }

    public void setData(GetOrderDataPojo data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
