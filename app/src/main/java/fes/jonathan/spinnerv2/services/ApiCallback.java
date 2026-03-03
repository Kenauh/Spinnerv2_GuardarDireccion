package fes.jonathan.spinnerv2.services;

public interface ApiCallback<T>{

    void onSuccess(T resolve);

    void onError(String error);
}
