package fotostudio.interfete;

import java.util.List;

public interface GenericRepository<T> {
    List<T> afisareToti();
    void adaugare(T obiect);
    T gasireDupaId(int id);
    void modificare(T obiect);
    void stergere(int id);
}
