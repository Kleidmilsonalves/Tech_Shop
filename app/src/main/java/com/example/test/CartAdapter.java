package com.example.test;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private List<Map.Entry<Product, Integer>> cartItems;
    private boolean isLoggedIn;

    public CartAdapter(List<Map.Entry<Product, Integer>> cartItems, boolean isLoggedIn) {
        this.cartItems = cartItems;
        this.isLoggedIn = isLoggedIn;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        Map.Entry<Product, Integer> entry = cartItems.get(position);
        Product product = entry.getKey();
        int quantity = entry.getValue();

        holder.productName.setText(product.getName());
        holder.productPrice.setText(product.getPrice());
        holder.productImage.setImageResource(product.getImageResource());
        holder.quantityText.setText(String.valueOf(quantity));

        // --- Controle de Ações com base no Login ---
        if (isLoggedIn) {
            holder.buyIcon.setAlpha(1.0f);
            holder.buyIcon.setOnClickListener(v -> {
                Toast.makeText(v.getContext(), "Compra de " + product.getName() + " realizada!", Toast.LENGTH_SHORT).show();
            });
        } else {
            holder.buyIcon.setAlpha(0.5f);
            holder.buyIcon.setOnClickListener(v -> {
                Toast.makeText(v.getContext(), "Por favor, faça login para comprar", Toast.LENGTH_SHORT).show();
                v.getContext().startActivity(new Intent(v.getContext(), LoginActivity.class));
            });
        }

        holder.deleteIcon.setOnClickListener(v -> {
            Cart.getInstance().removeProductCompletely(product);
            updateCartItems();
        });

        // --- Controle de Quantidade ---
        holder.increaseQuantityButton.setOnClickListener(v -> {
            Cart.getInstance().addProduct(product);
            updateCartItems();
        });

        holder.decreaseQuantityButton.setOnClickListener(v -> {
            if (quantity > 1) {
                Cart.getInstance().removeProduct(product);
                updateCartItems();
            } else {
                Toast.makeText(v.getContext(), "A quantidade mínima é 1", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    private void updateCartItems() {
        cartItems = Cart.getInstance().getCartItems();
        notifyDataSetChanged();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productPrice;
        TextView quantityText;
        ImageView increaseQuantityButton;
        ImageView decreaseQuantityButton;
        ImageView buyIcon;
        ImageView deleteIcon;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            quantityText = itemView.findViewById(R.id.quantity_text);
            increaseQuantityButton = itemView.findViewById(R.id.increase_quantity_button);
            decreaseQuantityButton = itemView.findViewById(R.id.decrease_quantity_button);
            buyIcon = itemView.findViewById(R.id.buy_icon);
            deleteIcon = itemView.findViewById(R.id.delete_icon);
        }
    }
}
