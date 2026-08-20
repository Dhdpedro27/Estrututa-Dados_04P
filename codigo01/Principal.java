public  class Principal{
    public static void main(String[] args) {
        No obj = new No("rarafel");
        obj.setNextNo(new No("cecilia"));
        obj.getNextNo().setNextNo(new No ("joaquim"));
        System.out.println(obj.getDado());
        System.out.println(obj.getNextNo().getDado());
        System.out.println(obj.getNextNo().getNextNo().getDado());

        No aux =obj;
        while (aux !=null){
            System.out.println(aux.getDado());
            aux = aux.getNextNo();
        }
    }
}