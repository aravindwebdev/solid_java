class Shape{
    public static void main(String[] args){
        Rectangle rectangle = new Square();
        System.out.println(rectangle.size(2));
        System.out.println(rectangle.height(3));
    }
}

class Rectangle{
    public int size(int size){
        return size*2;
    }
    public int height(int height){
        return height*3;
    }
}

class Square extends Rectangle{
    @Override
    public int size(int size){
        return size*2;
    }
    @Override
    public int height(int height){
        return height*3;
    }
}