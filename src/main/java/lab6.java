import java.util.*;

public class lab6 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        RBtree tree = new RBtree();
        Random rand = new Random();
        boolean exit = false;

        while (!exit)
        {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Заповнити дерево випадковими числами");
            System.out.println("2. Заповнити дерево впорядкованими числами");
            System.out.println("3. Ввести числа самостійно");
            System.out.println("4. Додати елемент");
            System.out.println("5. Видалити елемент");
            System.out.println("6. Обхід дерева (in-order)");
            System.out.println("7. Відобразити дерево");
            System.out.println("0. Вийти");
            System.out.print("Виберіть опцію: ");

            int choice = scanner.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.print("Скільки чисел додати? ");
                    int n1 = scanner.nextInt();
                    for (int i = 0; i < n1; i++)
                    {
                        int num = rand.nextInt(100);
                        System.out.print(num + " ");
                        tree.insert(num);
                    }
                    System.out.println("\nДерево заповнено випадковими числами.");
                    break;

                case 2:
                    System.out.print("Скільки чисел додати? ");
                    int n2 = scanner.nextInt();
                    for (int i = 1; i <= n2; i++)
                    {
                        System.out.print(i + " ");
                        tree.insert(i);
                    }
                    System.out.println("\nДерево заповнено впорядкованими числами.");
                    break;

                case 3:
                    System.out.print("Скільки чисел введете? ");
                    int n3 = scanner.nextInt();
                    System.out.println("Введіть числа через Enter:");
                    for (int i = 0; i < n3; i++)
                    {
                        int num = scanner.nextInt();
                        tree.insert(num);
                    }
                    System.out.println("Дані додані в дерево.");
                    break;

                case 4:
                    System.out.print("Введіть число для додавання: ");
                    int addNum = scanner.nextInt();
                    tree.insert(addNum);
                    System.out.println(addNum + " додано до дерева.");
                    break;

                case 5:
                    System.out.print("Введіть число для видалення: ");
                    int delNum = scanner.nextInt();
                    tree.delete(delNum);
                    System.out.println("Вузол " + delNum + " видалено (якщо він існував).");
                    break;

                case 6:
                    System.out.println("Обхід дерева (in-order):");
                    tree.inorder();
                    break;

                case 7:
                    System.out.println("Відображення дерева:");
                    tree.printTree();
                    break;

                case 0:
                    exit = true;
                    System.out.println("Вихід з програми...");
                    break;

                default:
                    System.out.println("Невірний вибір! Спробуйте ще раз.");
            }
        }
        scanner.close();
    }
}
