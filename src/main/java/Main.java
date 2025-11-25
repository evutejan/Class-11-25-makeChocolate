public class Main {
    public static int makeChocolate (int small, int big,int goal){
        int many=(goal-(big*5));
        if (many>small) {
            return small-many;
        }
        else return many;
    }
    public static void main(String[] args) {
        System.out.println(makeChocolate(4, 1, 9));
        System.out.println(makeChocolate(4, 1, 7));
        System.out.println(makeChocolate(4, 1, 10));
    }
}
