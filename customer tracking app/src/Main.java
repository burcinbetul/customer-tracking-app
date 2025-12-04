//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(12,12,"betül","elma");
        ll.add(34,34,"burcin","ayva");
        ll.add(85,85,"Tugba","kalem");
        ll.print();
        System.out.println();
        ll.remove(12);
        ll.print();
        System.out.println();
        ll.update(85,"kağıt");
        ll.print();

        /*12 betül 12 elma
        34 burcin 34 ayva
        85 Tugba 85 kalem

        34 burcin 34 ayva
        85 Tugba 85 kalem

        Customer with id 85 updated. New product: kağıt
        34 burcin 34 ayva
        85 Tugba 85 kağıt*/




    }
}