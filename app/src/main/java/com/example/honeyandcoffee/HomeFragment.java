package com.example.honeyandcoffee;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeFragment extends Fragment {

    private int cartCount = 0;
    private double cartTotal = 0.0;

    private TextView catAll, catHoney, catEspresso, catColdBrew;

    private ImageView ivLeftDrink, ivRightDrink;
    private TextView tvLeftTitle, tvLeftRating, tvLeftPrice, btnAddLeft;
    private TextView tvRightTitle, tvRightRating, tvRightPrice, btnAddRight;
    private View cardLeftDrink, cardRightDrink;

    private String leftName, leftDesc;
    private double leftPriceVal;

    private String rightName, rightDesc;
    private double rightPriceVal;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        catAll = view.findViewById(R.id.cat_all);
        catHoney = view.findViewById(R.id.cat_honey);
        catEspresso = view.findViewById(R.id.cat_espresso);
        catColdBrew = view.findViewById(R.id.cat_cold_brew);

        cardLeftDrink = view.findViewById(R.id.card_left_drink);
        cardRightDrink = view.findViewById(R.id.card_right_drink);

        ivLeftDrink = view.findViewById(R.id.iv_left_drink);
        tvLeftTitle = view.findViewById(R.id.tv_left_title);
        tvLeftRating = view.findViewById(R.id.tv_left_rating);
        tvLeftPrice = view.findViewById(R.id.tv_left_price);
        btnAddLeft = view.findViewById(R.id.btn_add_left);

        ivRightDrink = view.findViewById(R.id.iv_right_drink);
        tvRightTitle = view.findViewById(R.id.tv_right_title);
        tvRightRating = view.findViewById(R.id.tv_right_rating);
        tvRightPrice = view.findViewById(R.id.tv_right_price);
        btnAddRight = view.findViewById(R.id.btn_add_right);

        View cardCoffeeOfDay = view.findViewById(R.id.card_coffee_of_day);
        TextView tvViewDetails = view.findViewById(R.id.tv_view_details);
        View ivNotifications = view.findViewById(R.id.iv_notifications);
        View ivProfileTop = view.findViewById(R.id.iv_profile_top);

        catAll.setOnClickListener(v -> selectCategory("All"));
        catHoney.setOnClickListener(v -> selectCategory("Honey Specials"));
        catEspresso.setOnClickListener(v -> selectCategory("Espresso"));
        catColdBrew.setOnClickListener(v -> selectCategory("Cold Brew"));

        selectCategory("All");

        View.OnClickListener openCoffeeOfDay = v -> showDrinkDialog(
                "Iced Honeycomb Latte",
                "Smooth espresso, chilled milk and golden honeycomb notes.",
                4.80
        );
        cardCoffeeOfDay.setOnClickListener(openCoffeeOfDay);
        tvViewDetails.setOnClickListener(openCoffeeOfDay);

        cardLeftDrink.setOnClickListener(v -> showDrinkDialog(leftName, leftDesc, leftPriceVal));
        cardRightDrink.setOnClickListener(v -> showDrinkDialog(rightName, rightDesc, rightPriceVal));

        btnAddLeft.setOnClickListener(v -> addToCart(leftName, leftPriceVal));
        btnAddRight.setOnClickListener(v -> addToCart(rightName, rightPriceVal));

        ivNotifications.setOnClickListener(v -> Toast.makeText(
                requireContext(),
                "Honey Club: 10% off Honeycomb drinks today!",
                Toast.LENGTH_SHORT
        ).show());

        ivProfileTop.setOnClickListener(v -> openBottomTab(R.id.nav_profile));
    }

    private void selectCategory(String category) {
        resetCategoryStyles();

        TextView selectedChip;
        switch (category) {
            case "Honey Specials":
                selectedChip = catHoney;
                bindLeftCard(
                        R.drawable.img_honey_cinnamon_latte,
                        "Honey Cinnamon\nLatte",
                        "★ 4.9",
                        4.90,
                        "Velvety steamed milk, espresso, wildflower honey and warm Ceylon cinnamon."
                );
                bindRightCard(
                        R.drawable.img_honeycomb_macchiato,
                        "Honeycomb\nMacchiato",
                        "★ 4.8",
                        4.75,
                        "Layered espresso macchiato topped with caramelized honeycomb crunch."
                );
                break;

            case "Espresso":
                selectedChip = catEspresso;
                bindLeftCard(
                        R.drawable.img_bees_knees_mocha,
                        "Bee's Knees\nMocha",
                        "★ 4.9",
                        5.20,
                        "Rich dark chocolate espresso infused with golden blossom honey."
                );
                bindRightCard(
                        R.drawable.img_honeycomb_affogato,
                        "Honeycomb\nAffogato",
                        "★ 4.9",
                        5.10,
                        "Creamy vanilla gelato drowned in a double shot of hot espresso."
                );
                break;

            case "Cold Brew":
                selectedChip = catColdBrew;
                bindLeftCard(
                        R.drawable.img_bee_sting_cold_brew,
                        "Bee Sting\nCold Brew",
                        "★ 4.9",
                        4.20,
                        "Slow-steeped 18-hour cold brew finished with sweet honey and subtle spice."
                );
                bindRightCard(
                        R.drawable.img_salted_honey_cold_brew,
                        "Salted Honey\nCold Brew",
                        "★ 4.8",
                        4.50,
                        "Smooth cold brew crowned with whipped sea-salt honey cold foam."
                );
                break;

            default:
                selectedChip = catAll;
                bindLeftCard(
                        R.drawable.img_honeycomb_affogato,
                        "Honeycomb\nAffogato",
                        "★ 4.9",
                        5.10,
                        "Creamy vanilla scoop drowned in hot espresso with crunchy honeycomb."
                );
                bindRightCard(
                        R.drawable.img_bee_sting_cold_brew,
                        "Bee Sting\nCold Brew",
                        "★ 4.9",
                        4.20,
                        "Slow-steeped cold brew with sweet honey and a gentle spice kick."
                );
                break;
        }

        selectedChip.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_selected));
        selectedChip.setTextColor(ContextCompat.getColor(requireContext(), R.color.pure_white));
    }

    private void bindLeftCard(int imgRes, String displayTitle, String rating, double price, String desc) {
        ivLeftDrink.setImageResource(imgRes);
        tvLeftTitle.setText(displayTitle);
        tvLeftRating.setText(rating);
        tvLeftPrice.setText(String.format("$%.2f", price));

        leftName = displayTitle.replace("\n", " ");
        leftPriceVal = price;
        leftDesc = desc;
    }

    private void bindRightCard(int imgRes, String displayTitle, String rating, double price, String desc) {
        ivRightDrink.setImageResource(imgRes);
        tvRightTitle.setText(displayTitle);
        tvRightRating.setText(rating);
        tvRightPrice.setText(String.format("$%.2f", price));

        rightName = displayTitle.replace("\n", " ");
        rightPriceVal = price;
        rightDesc = desc;
    }

    private void resetCategoryStyles() {
        TextView[] chips = {catAll, catHoney, catEspresso, catColdBrew};
        for (TextView chip : chips) {
            chip.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.bg_chip_unselected));
            chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_primary));
        }
    }

    private void addToCart(String name, double price) {
        cartCount++;
        cartTotal += price;
        Toast.makeText(
                requireContext(),
                String.format("Added %s (%d items • $%.2f)", name, cartCount, cartTotal),
                Toast.LENGTH_SHORT
        ).show();
    }

    private void showDrinkDialog(String title, String description, double price) {
        new AlertDialog.Builder(requireContext())
                .setTitle(String.format("%s — $%.2f", title, price))
                .setMessage(description)
                .setPositiveButton("Add to Cart", (dialog, which) -> addToCart(title, price))
                .setNegativeButton("Close", null)
                .show();
    }

    private void openBottomTab(int menuItemId) {
        if (getActivity() != null) {
            BottomNavigationView bottomNav = getActivity().findViewById(R.id.bottom_navigation);
            if (bottomNav != null && bottomNav.getMenu().findItem(menuItemId) != null) {
                bottomNav.setSelectedItemId(menuItemId);
            }
        }
    }
}