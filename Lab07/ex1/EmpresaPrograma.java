import java.util.*;

// SWEETS
class Employee {
    private String name;
    private long emp_num;
    private double salary;

    public Employee(String name, long emp_num, double salary) {
        this.name = name;
        this.emp_num = emp_num;
        this.salary = salary;
    }

    public String getName() { 
        return name; 
    }

    public long getEmpNum() { 
        return emp_num; 
    }

    public double getSalary() {
        return salary;
    }
}

class Database {
    private Vector<Employee> employees;

    public Database() {
        employees = new Vector<>();
    }

    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }

    public void deleteEmployee(long emp_num) {
        employees.removeIf(e -> e.getEmpNum() == emp_num);
    }

    public Employee[] getAllEmployees() {
        return employees.toArray(new Employee[0]);
    }
}

// Petiscos
class Empregado {
    private String nome;
    private String apelido;
    private int codigo;
    private double salario;

    public Empregado(String nome, String apelido, int codigo, double salario) {
        this.nome = nome;
        this.apelido = apelido;
        this.codigo = codigo;
        this.salario = salario;
    }

    public String nome() { 
        return nome; 
    }

    public String apelido() { 
        return apelido; 
    }
    
    public int codigo() { 
        return codigo; 
    }
    
    public double salario() { 
        return salario; 
    }
}

class Registos {
    private ArrayList<Empregado> empregados;

    public Registos() {
        empregados = new ArrayList<>();
    }

    public void insere(Empregado emp) {
        empregados.add(emp);
    }

    public void remove(int codigo) {
        empregados.removeIf(e -> e.codigo() == codigo);
    }

    public boolean isEmpregado(int codigo) {
        return empregados.stream().anyMatch(e -> e.codigo() == codigo);
    }

    public List<Empregado> listaDeEmpregados() {
        return new ArrayList<>(empregados);
    }
}

// Interface unida
interface Empresa {
    void add(String nome, String apelido, int codigo, double salario);
    void remove(int codigo);
    boolean exists(int codigo);
    void printAll();
}

// Adapters
class DatabaseAdapter implements Empresa {
    private Database db;

    public DatabaseAdapter(Database db) {
        this.db = db;
    }

    @Override
    public void add(String nome, String apelido, int codigo, double salario) {
        db.addEmployee(new Employee(nome + " " + apelido, codigo, salario));
    }

    @Override
    public void remove(int codigo) {
        db.deleteEmployee(codigo);
    }

    @Override
    public boolean exists(int codigo) {
        for (Employee e : db.getAllEmployees()) {
            if (e.getEmpNum() == codigo) 
                return true;
        }
        return false;
    }

    @Override
    public void printAll() {
        for (Employee e : db.getAllEmployees()) {
            System.out.println(e.getEmpNum() + " - " + e.getName() + " - " + e.getSalary());
        }
    }
}

class RegistosAdapter implements Empresa {
    private Registos reg;

    public RegistosAdapter(Registos reg) {
        this.reg = reg;
    }

    @Override
    public void add(String nome, String apelido, int codigo, double salario) {
        reg.insere(new Empregado(nome, apelido, codigo, salario));
    }

    @Override
    public void remove(int codigo) {
        reg.remove(codigo);
    }

    @Override
    public boolean exists(int codigo) {
        return reg.isEmpregado(codigo);
    }

    @Override
    public void printAll() {
        for (Empregado e : reg.listaDeEmpregados()) {
            System.out.println(e.codigo() + " - " + e.nome() + " " + e.apelido() + " - " + e.salario());
        }
    }
}

// Empresa unida
class Empresa2 {
    private Empresa sweets;
    private Empresa petiscos;

    public Empresa2(Empresa sweets, Empresa petiscos) {
        this.sweets = sweets;
        this.petiscos = petiscos;
    }

    public void add(String nome, String apelido, int codigo, double salario, boolean paraSweets) {
        if (paraSweets)
            sweets.add(nome, apelido, codigo, salario);
        else
            petiscos.add(nome, apelido, codigo, salario);
    }

    public void remove(int codigo) {
        sweets.remove(codigo);
        petiscos.remove(codigo);
    }

    public boolean exists(int codigo) {
        return sweets.exists(codigo) || petiscos.exists(codigo);
    }

    public void printAll() {
        System.out.println("\n--- SWEETS ---");
        sweets.printAll();
        System.out.println("\n--- PETISCOS ---");
        petiscos.printAll();
    }
}

// Main de teste
public class EmpresaPrograma {
    public static void main(String[] args) {

        Empresa sweets = new DatabaseAdapter(new Database());
        Empresa petiscos = new RegistosAdapter(new Registos());
        Empresa2 empfinal = new Empresa2(sweets, petiscos);

        empfinal.add("Ana", "Branca", 1, 1000, true);   // Vai para SWEETS
        empfinal.add("Paulo", "Sousa", 3, 1000, true);   // Vai para SWEETS
        empfinal.add("Pedro", "Rocha", 2, 1300, false);  // Vai para PETISCOS

        empfinal.printAll();

        System.out.println("\nExiste funcionário código 1? " + empfinal.exists(1));
        empfinal.remove(1);

        System.out.println("\nDepois de remover código 1:");
        empfinal.printAll();
    }
}
