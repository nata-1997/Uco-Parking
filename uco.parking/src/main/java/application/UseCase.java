package application;

public interface UseCase <D, R>{

    R execute(D data);
}
