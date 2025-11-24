package com.nukkadshops.payment_integration.data.network;



import com.nukkadshops.payment_integration.data.models.CancelRequest;
import com.nukkadshops.payment_integration.data.models.CancelResponse;
import com.nukkadshops.payment_integration.data.models.StatusRequest;
import com.nukkadshops.payment_integration.data.models.StatusResponse;
import com.nukkadshops.payment_integration.data.models.UploadRequest;
import com.nukkadshops.payment_integration.data.models.UploadResponse;
import com.nukkadshops.payment_integration.data.models.VoidRequest;
import com.nukkadshops.payment_integration.data.models.VoidResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/upload")
    Call<UploadResponse> uploadResponseCall(@Body UploadRequest request);

    @POST("api/status")
    Call<StatusResponse> statusResponseCall(@Body StatusRequest request);

    @POST("api/force-cancel")
    Call<CancelResponse> cancelResponseCall(@Body CancelRequest request);

    @POST("api/void")
    Call<VoidResponse> voidResponseCall(@Body VoidRequest request);
}
