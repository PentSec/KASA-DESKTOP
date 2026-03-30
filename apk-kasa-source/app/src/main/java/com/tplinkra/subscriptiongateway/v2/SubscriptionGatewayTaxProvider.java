package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.subscriptiongateway.v2.impl.CreateOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.IsTaxEnabledRequest;
import com.tplinkra.subscriptiongateway.v2.impl.IsTaxEnabledResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListOrdersRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListOrdersResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListRefundsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListRefundsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RatesForLocationRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RatesForLocationResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.TaxForOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.TaxForOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateRefundResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface SubscriptionGatewayTaxProvider {
    CreateOrderResponse createOrder(CreateOrderRequest createOrderRequest) throws Exception;

    CreateRefundResponse createRefund(CreateRefundRequest createRefundRequest) throws Exception;

    DeleteOrderResponse deleteOrder(DeleteOrderRequest deleteOrderRequest) throws Exception;

    DeleteRefundResponse deleteRefund(DeleteRefundRequest deleteRefundRequest) throws Exception;

    IsTaxEnabledResponse isTaxEnabled(IsTaxEnabledRequest isTaxEnabledRequest) throws Exception;

    ListOrdersResponse listOrders(ListOrdersRequest listOrdersRequest) throws Exception;

    ListRefundsResponse listRefunds(ListRefundsRequest listRefundsRequest) throws Exception;

    RatesForLocationResponse ratesForLocation(RatesForLocationRequest ratesForLocationRequest) throws Exception;

    RetrieveOrderResponse retrieveOrder(RetrieveOrderRequest retrieveOrderRequest) throws Exception;

    RetrieveRefundResponse retrieveRefund(RetrieveRefundRequest retrieveRefundRequest) throws Exception;

    TaxForOrderResponse taxForOrder(TaxForOrderRequest taxForOrderRequest) throws Exception;

    UpdateOrderResponse updateOrder(UpdateOrderRequest updateOrderRequest) throws Exception;

    UpdateRefundResponse updateRefund(UpdateRefundRequest updateRefundRequest) throws Exception;
}
