public class Main {
    public static void main(String[] args) {
        Camera myFavouriteCamera = new Camera();
        myFavouriteCamera.takePicture("portrait");
        myFavouriteCamera.takePicture(12);
        myFavouriteCamera.takePicture("Landscape", 24);
    }
}
