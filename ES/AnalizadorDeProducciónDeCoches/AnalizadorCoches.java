import java.util.ArrayList; // Importa la herramienta "ArrayList" para crear listas dinámicas donde guardar datos (データを保存(ほぞん)するための動的(どうてき)なリストを作(つく)る「ArrayList」ツールをインポートします)
import java.util.List; // Importa la interfaz "List", que es el molde general para manejar listas (リストを扱(あつか)うための一般的(いっぱんてき)な型(かた)である「List」インターフェースをインポートします)
import java.util.Scanner;

// Define una clase llamada "Coche" que sirve como plano para crear objetos de tipo coche (車(くるま)のオブジェクトを作(つく)るための設計図(せっけいず)となる「Coche」クラスを定義(ていぎ)します)
class Coche {
    String marca; // Variable de texto (String) para guardar el nombre de la marca del coche (車(くるま)のブランド名(めい)を保存(ほぞん)する文字列(もじれつ)変数(へんすう)です)
    int cantidadProducida; // Variable numérica entera (int) para guardar cuántos coches se fabricaron (何台(なんだい)の車(くるま)が作(つく)られたかを保存(ほぞん)する整数(せいすう)変数(へんすう)です)

    // Constructor: un método especial que se ejecuta automáticamente cuando creamos un nuevo "Coche" (コンストラクタ：新(あたら)しい「Coche」を作(つく)る時(とき)に自動的(じどうてき)に実行(じっこう)される特別(とくべつ)なメソッドです)
    public Coche(String marca, int cantidadProducida) {
        this.marca = marca; // "this.marca" es la variable de esta clase; le guardamos el valor que nos pasaron al crear el coche (「this.marca」はこのクラスの変数(へんすう)で、車(くるま)を作(つく)る時(とき)に渡(わた)された値(あたい)を保存(ほぞん)します)
        this.cantidadProducida = cantidadProducida; // Guardamos la cantidad recibida en la variable "cantidadProducida" de este objeto (受(う)け取(と)った数量(すうりょう)をこのオブジェクトの「cantidadProducida」変数(へんすう)に保存(ほぞん)します)
    } // Cierra el bloque del constructor (コンストラクタのブロックを閉(と)じます)
} // Cierra la definición de la clase Coche (Cocheクラスの定義(ていぎ)を閉(と)じます)

// Define la clase principal pública que debe llamarse igual que el archivo (ファイル名(めい)と同(おな)じ名前(なまえ)にする必要(ひつよう)があるパブリックなメインクラスを定義(ていぎ)します)
public class AnalizadorCoches {

    // El método "main" es el punto de entrada; Java siempre empieza a leer y ejecutar el programa desde aquí (「main」メソッドは入口(いりぐち)です。Javaは常(つね)にここからプログラムを読(よ)んで実行(じっこう)し始(はじ)めます)
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Crea una lista vacía llamada "produccion" que solo aceptará objetos de tipo "Coche" (「Coche」型のオブジェクトだけを受(う)け入(い)れる「produccion」という空(から)のリストを作(つく)ります)
        List<Coche> produccion = new ArrayList<>();

        int cantidadRegistros = leerEnteroPositivo(scanner);

        for (int i = 0; i < cantidadRegistros; i++) {
            System.out.println("--- Registro #" + (i + 1) + " / 記録(きろく) #" + (i + 1) + " ---");
        }

            System.out.
----
        // ".add()" es una función que mete un nuevo elemento dentro de la lista (「.add()」はリストの中(なか)に新(あたら)しい要素(ようそ)を入(い)れる関数(かんすう)です)
        produccion.add(new Coche("Toyota", 1500)); // Crea un coche Toyota con 1500 unidades y lo añade a la lista (1500台(だい)のトヨタ車(しゃ)を作(つく)り、リストに追加(ついか)します)
        produccion.add(new Coche("Honda", 1200)); // Crea un coche Honda con 1200 unidades y lo añade a la lista (1200台(だい)のホンダ車(しゃ)を作(つく)り、リストに追加(ついか)します)
        produccion.add(new Coche("Ford", 950)); // Crea un coche Ford con 950 unidades y lo añade a la lista (950台(だい)のフォード車(しゃ)を作(つく)り、リストに追加(ついか)します)
        produccion.add(new Coche("Nissan", 1800)); // Crea un coche Nissan con 1800 unidades y lo añade a la lista (1800台(だい)の日産車(にっさんしゃ)を作(つく)り、リストに追加(ついか)します)

        int totalCoches = 0; // Crea una variable en cero para ir sumando el total de coches fabricados (製造(せいぞう)された車(くるま)の合計(ごうけい)を足(た)していくために、ゼロの変数(へんすう)を作(つく)ります)
        Coche cocheMasProducido = produccion.get(0); // Supone que el primer coche de la lista (posición 0) es el que más produjo (リストの最初(さいしょ)の車(くるま)（位置(いち)0）が最(もっと)も多(おお)く生産(せいさん)したと仮定(かてい)します)

        // Bucle "for-each": recorre la lista uno por uno y guarda cada elemento temporalmente en la variable "c" (「for-each」ループ：リストを1つずつ確認(かくにん)し、各(かく)要素(ようそ)を一時的(いちじてき)に変数(へんすう)「c」に保存(ほぞん)します)
        for (Coche c : produccion) {
            totalCoches = totalCoches + c.cantidadProducida; // Toma el total actual y le suma la cantidad de coches de la marca que estamos revisando ahora (現在(げんざい)の合計(ごうけい)に、今(いま)確認(かくにん)しているブランドの車(くるま)の数(かず)を足(た)します)

            // "if" evalúa una condición: si la producción de "c" es mayor que la del récord actual... (「if」は条件(じょうけん)を評価(ひょうか)します。もし「c」の生産量(せいさんりょう)が現在(げんざい)の記録(きろく)より大(おお)きければ...)
            if (c.cantidadProducida > cocheMasProducido.cantidadProducida) {
                cocheMasProducido = c; // ...actualiza el récord para que ahora "c" sea el coche más producido (...記録(きろく)を更新(こうしん)し、今(いま)は「c」が最(もっと)も多(おお)く生産(せいさん)された車(くるま)になるようにします)
            } // Cierra el bloque del "if" (「if」のブロックを閉(と)じます)
        } // Cierra el bloque del bucle "for" (「for」ループのブロックを閉(と)じます)

        // "(double)" convierte los enteros a números con decimales para que la división sea exacta (「(double)」は正確(せいかく)な割(わ)り算(ざん)にするために、整数(せいすう)を小数点(しょうすうてん)のある数(かず)に変換(へんかん)します)
        // ".size()" es una función que devuelve cuántos elementos hay en la lista (en este caso, 4) (「.size()」はリストに要素(ようそ)がいくつあるかを返(かえ)す関数(かんすう)です（この場合(ばあい)は4）)
        double promedio = (double) totalCoches / produccion.size();

        // "System.out.println()" es la función que imprime texto en la pantalla y hace un salto de línea al final (「System.out.println()」は画面(がめん)にテキストを表示(ひょうじ)し、最後(さいご)に改行(かいぎょう)する関数(かんすう)です)
        System.out.println("=== REPORTE DE PRODUCCIÓN / 生産(せいさん)レポート ==="); // Muestra el título del reporte en la consola (コンソールにレポートのタイトルを表示(ひょうじ)します)
        System.out.println("Total de coches fabricados: " + totalCoches); // Imprime el texto y le pega (+) el número guardado en "totalCoches" (テキストを表示(ひょうじ)し、「totalCoches」に保存(ほぞん)された数字(すうじ)を(+)でくっつけます)
        System.out.println("Promedio por marca: " + promedio); // Imprime el promedio calculado con decimales (小数点(しょうすうてん)を含(ふく)む計算(けいさん)された平均(へいきん)を表示(ひょうじ)します)
        System.out.println("Marca líder: " + cocheMasProducido.marca + " (" + cocheMasProducido.cantidadProducida + " unidades)"); // Muestra el nombre y cantidad de la marca ganadora (優勝(ゆうしょう)したブランドの名前(なまえ)と数量(すうりょう)を表示(ひょうじ)します)
    } // Cierra el bloque del método "main" (「main」メソッドのブロックを閉(と)じます)
} // Cierra el bloque de la clase principal "AnalizadorCoches" (メインクラス「AnalizadorCoches」のブロックを閉(と)じます)
