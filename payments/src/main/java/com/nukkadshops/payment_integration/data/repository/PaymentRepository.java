package com.nukkadshops.payment_integration.data.repository;

import com.nukkadshops.payment_integration.data.models.CancelRequest;
import com.nukkadshops.payment_integration.data.models.CancelResponse;
import com.nukkadshops.payment_integration.data.models.StatusRequest;
import com.nukkadshops.payment_integration.data.models.StatusResponse;
import com.nukkadshops.payment_integration.data.models.UploadRequest;
import com.nukkadshops.payment_integration.data.models.UploadResponse;
import com.nukkadshops.payment_integration.data.models.VoidRequest;
import com.nukkadshops.payment_integration.data.models.VoidResponse;
import com.nukkadshops.payment_integration.data.network.ApiClient;
import com.nukkadshops.payment_integration.data.network.ApiService;
import com.nukkadshops.payment_integration.sdk.PaymentConfig;

import retrofit2.Callback;
public class PaymentRepository {
    ApiService apiService;

    public PaymentRepository(PaymentConfig config) {
        apiService = ApiClient.getClient(config).create(ApiService.class);
    }

    public void upload(UploadRequest request, Callback<UploadResponse>callback) {
        apiService.uploadResponseCall(request).enqueue(callback);
    }

    public void status(StatusRequest requests, Callback<StatusResponse> callback) {
        apiService.statusResponseCall(requests).enqueue(callback);
    }

    public void cancel(CancelRequest request, Callback<CancelResponse> callback) {
        apiService.cancelResponseCall(request).enqueue(callback);
    }
    public void voidTransaction(VoidRequest request, Callback<VoidResponse> callback) {
        apiService.voidResponseCall(request).enqueue(callback);
    }
}
