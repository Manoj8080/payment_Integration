package com.nukkadshops.payment_integration.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.nukkadshops.payment_integration.data.models.VoidRequest;
import com.nukkadshops.payment_integration.data.models.VoidResponse;
import com.nukkadshops.payment_integration.data.repository.PaymentRepository;
import com.nukkadshops.payment_integration.sdk.PaymentConfig;
import com.nukkadshops.payment_integration.sdk.VoidState;

public class VoidViewModel extends ViewModel {

    public MutableLiveData<VoidState> state =
            new MutableLiveData<>(VoidState.IDLE);

    public MutableLiveData<VoidResponse> res1 =
            new MutableLiveData<>();

    PaymentRepository repo;

    public VoidViewModel(PaymentConfig c) {
        repo = new PaymentRepository(c);
    }

    public void voidPayment(VoidRequest req){
        state.setValue(VoidState.PROCESSING);

        repo.voidTransaction(req, new retrofit2.Callback<VoidResponse>() {
            @Override
            public void onResponse(retrofit2.Call<VoidResponse> call, retrofit2.Response<VoidResponse> response) {
                res1.setValue(response.body());
                state.setValue(VoidState.APPROVED);
            }

            @Override
            public void onFailure(retrofit2.Call<VoidResponse> call, Throwable t) {
                state.setValue(VoidState.ERROR);
            }
        });
    }
}
