// Cart Page JavaScript

document.addEventListener('DOMContentLoaded', function() {
    initCartInteractions();
    initQuantityControls();
    initWishlist();
    initCheckout();
});

// Initialize cart interactions
function initCartInteractions() {
    // Clear cart functionality
    const clearCartBtn = document.getElementById('clear-cart');
    if (clearCartBtn) {
        clearCartBtn.addEventListener('click', clearCart);
    }
    
    // Remove individual items
    document.addEventListener('click', async (e) => {
        if (e.target.closest('.remove-btn')) {
            e.preventDefault();
            const button = e.target.closest('.remove-btn');
            const productId = button.dataset.productId;
            
            if (productId) {
                await removeFromCart(productId);
            }
        }
    });
}

// Initialize quantity controls
function initQuantityControls() {
    document.addEventListener('click', async (e) => {
        if (e.target.closest('.quantity-btn')) {
            e.preventDefault();
            const button = e.target.closest('.quantity-btn');
            const productId = button.dataset.productId;
            const action = button.dataset.action;
            
            if (productId && action) {
                const quantityInput = document.querySelector(`input[data-product-id="${productId}"]`);
                let newQuantity = parseInt(quantityInput.value);
                
                if (action === 'increase' && newQuantity < 10) {
                    newQuantity++;
                } else if (action === 'decrease' && newQuantity > 1) {
                    newQuantity--;
                }
                
                if (newQuantity !== parseInt(quantityInput.value)) {
                    await updateCartItem(productId, newQuantity);
                }
            }
        }
    });
    
    // Handle direct input changes
    document.addEventListener('change', async (e) => {
        if (e.target.classList.contains('quantity-input')) {
            const productId = e.target.dataset.productId;
            const quantity = parseInt(e.target.value);
            
            if (productId && quantity > 0 && quantity <= 10) {
                await updateCartItem(productId, quantity);
            } else {
                // Reset to previous value if invalid
                e.target.value = e.target.dataset.previousValue || 1;
            }
        }
    });
    
    // Store previous values for validation
    document.addEventListener('focus', (e) => {
        if (e.target.classList.contains('quantity-input')) {
            e.target.dataset.previousValue = e.target.value;
        }
    });
}

// Initialize wishlist functionality
function initWishlist() {
    document.addEventListener('click', async (e) => {
        if (e.target.closest('.wishlist-btn')) {
            e.preventDefault();
            const button = e.target.closest('.wishlist-btn');
            const productId = button.dataset.productId;
            
            if (productId) {
                await toggleWishlist(productId, button);
            }
        }
    });
}

// Initialize checkout
function initCheckout() {
    const checkoutBtn = document.getElementById('checkout-btn');
    if (checkoutBtn) {
        checkoutBtn.addEventListener('click', proceedToCheckout);
    }
}

// Update cart item quantity
async function updateCartItem(productId, quantity) {
    try {
        const cartItem = document.querySelector(`[data-product-id="${productId}"]`).closest('.cart-item');
        cartItem.classList.add('updating');
        
        const response = await fetch('/cart/update', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: `productId=${productId}&quantity=${quantity}`
        });
        
        const result = await response.text();
        
        if (result.startsWith('error:')) {
            throw new Error(result.substring(6));
        }
        
        // Update the quantity input
        const quantityInput = document.querySelector(`input[data-product-id="${productId}"]`);
        quantityInput.value = quantity;
        
        // Reload the page to update totals
        setTimeout(() => {
            window.location.reload();
        }, 500);
        
    } catch (error) {
        console.error('Error updating cart item:', error);
        showNotification('Error updating quantity', 'error');
        
        // Reset quantity input
        const quantityInput = document.querySelector(`input[data-product-id="${productId}"]`);
        quantityInput.value = quantityInput.dataset.previousValue || 1;
    } finally {
        const cartItem = document.querySelector(`[data-product-id="${productId}"]`).closest('.cart-item');
        cartItem.classList.remove('updating');
    }
}

// Remove item from cart
async function removeFromCart(productId) {
    try {
        const cartItem = document.querySelector(`[data-product-id="${productId}"]`).closest('.cart-item');
        cartItem.classList.add('removing');
        
        const response = await fetch('/cart/remove', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: `productId=${productId}`
        });
        
        const result = await response.text();
        
        if (result.startsWith('error:')) {
            throw new Error(result.substring(6));
        }
        
        // Remove the item from DOM after animation
        setTimeout(() => {
            cartItem.remove();
            updateCartCount();
            checkEmptyCart();
        }, 300);
        
        showNotification('Item removed from cart', 'info');
        
    } catch (error) {
        console.error('Error removing item:', error);
        showNotification('Error removing item', 'error');
        
        // Reset item state
        const cartItem = document.querySelector(`[data-product-id="${productId}"]`).closest('.cart-item');
        cartItem.classList.remove('removing');
    }
}

// Clear entire cart
async function clearCart() {
    if (!confirm('Are you sure you want to clear your cart?')) {
        return;
    }
    
    try {
        const response = await fetch('/cart/clear', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            }
        });
        
        const result = await response.text();
        
        if (result.startsWith('error:')) {
            throw new Error(result.substring(6));
        }
        
        // Reload page to show empty cart
        window.location.reload();
        
    } catch (error) {
        console.error('Error clearing cart:', error);
        showNotification('Error clearing cart', 'error');
    }
}

// Toggle wishlist
async function toggleWishlist(productId, button) {
    try {
        const icon = button.querySelector('i');
        const isCurrentlyWishlisted = icon.classList.contains('fas');
        
        if (isCurrentlyWishlisted) {
            // Remove from wishlist
            icon.classList.remove('fas');
            icon.classList.add('far');
            button.style.color = '';
            localStorage.removeItem(`wishlist_${productId}`);
            showNotification('Removed from wishlist', 'info');
        } else {
            // Add to wishlist
            icon.classList.remove('far');
            icon.classList.add('fas');
            button.style.color = '#ff6b6b';
            localStorage.setItem(`wishlist_${productId}`, 'true');
            showNotification('Added to wishlist', 'success');
        }
    } catch (error) {
        console.error('Error toggling wishlist:', error);
        showNotification('Error updating wishlist', 'error');
    }
}

// Proceed to checkout
function proceedToCheckout() {
    // This would typically redirect to checkout page
    // For now, show a message
    showNotification('Checkout functionality coming soon!', 'info');
    
    // In a real implementation, you would:
    // window.location.href = '/checkout';
}

// Update cart count in navigation
function updateCartCount() {
    const cartCountElement = document.getElementById('cart-count');
    if (cartCountElement) {
        // Count remaining items in cart
        const cartItems = document.querySelectorAll('.cart-item');
        cartCountElement.textContent = cartItems.length;
    }
}

// Check if cart is empty and show appropriate message
function checkEmptyCart() {
    const cartItems = document.querySelectorAll('.cart-item');
    if (cartItems.length === 0) {
        // Hide cart items section and show empty cart message
        const cartSection = document.querySelector('.cart-section');
        const emptyCartSection = document.querySelector('.empty-cart');
        
        if (cartSection) cartSection.style.display = 'none';
        if (emptyCartSection) emptyCartSection.style.display = 'block';
    }
}

// Add to cart from recommended products
document.addEventListener('click', async (e) => {
    if (e.target.closest('.add-to-cart-btn')) {
        e.preventDefault();
        const button = e.target.closest('.add-to-cart-btn');
        const productId = button.dataset.productId;
        
        if (productId) {
            await addToCart(productId, 1);
            showNotification('Product added to cart!', 'success');
            updateCartCount();
        }
    }
});

// Add to cart function
async function addToCart(productId, quantity = 1) {
    try {
        const response = await fetch('/cart/add', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: `productId=${productId}&quantity=${quantity}`
        });
        
        const result = await response.text();
        
        if (result.startsWith('error:')) {
            throw new Error(result.substring(6));
        }
        
        return result;
    } catch (error) {
        console.error('Error adding to cart:', error);
        showNotification('Error adding product to cart', 'error');
    }
}

// Calculate and update totals
function updateTotals() {
    const cartItems = document.querySelectorAll('.cart-item');
    let subtotal = 0;
    let itemCount = 0;
    
    cartItems.forEach(item => {
        const quantity = parseInt(item.querySelector('.quantity-input').value);
        const price = parseFloat(item.querySelector('.current-price').textContent.replace('$', ''));
        const itemSubtotal = quantity * price;
        
        subtotal += itemSubtotal;
        itemCount += quantity;
        
        // Update item subtotal
        const subtotalElement = item.querySelector('.subtotal-amount');
        if (subtotalElement) {
            subtotalElement.textContent = `$${itemSubtotal.toFixed(2)}`;
        }
    });
    
    // Update summary totals
    const subtotalElement = document.querySelector('.summary-row .current-price');
    if (subtotalElement) {
        subtotalElement.textContent = `$${subtotal.toFixed(2)}`;
    }
    
    const taxElement = document.querySelector('.summary-row:nth-child(3) span:last-child');
    if (taxElement) {
        const tax = subtotal * 0.08;
        taxElement.textContent = `$${tax.toFixed(2)}`;
    }
    
    const totalElement = document.querySelector('.summary-row.total span:last-child');
    if (totalElement) {
        const total = subtotal * 1.08;
        totalElement.textContent = `$${total.toFixed(2)}`;
    }
    
    // Update cart count
    updateCartCount();
}

// Initialize cart state on page load
function initCartState() {
    // Load wishlist state
    const wishlistBtns = document.querySelectorAll('.wishlist-btn');
    wishlistBtns.forEach(btn => {
        const productId = btn.dataset.productId;
        const isWishlisted = localStorage.getItem(`wishlist_${productId}`) === 'true';
        
        if (isWishlisted) {
            const icon = btn.querySelector('i');
            icon.classList.remove('far');
            icon.classList.add('fas');
            btn.style.color = '#ff6b6b';
        }
    });
    
    // Update totals
    updateTotals();
}

// Initialize cart state when DOM is loaded
document.addEventListener('DOMContentLoaded', initCartState);

// Auto-save cart state
function autoSaveCart() {
    const cartItems = [];
    document.querySelectorAll('.cart-item').forEach(item => {
        const productId = item.querySelector('[data-product-id]').dataset.productId;
        const quantity = parseInt(item.querySelector('.quantity-input').value);
        cartItems.push({ productId, quantity });
    });
    
    localStorage.setItem('cartState', JSON.stringify(cartItems));
}

// Load cart state
function loadCartState() {
    const savedState = localStorage.getItem('cartState');
    if (savedState) {
        try {
            const cartItems = JSON.parse(savedState);
            // Apply saved state if needed
        } catch (error) {
            console.error('Error loading cart state:', error);
        }
    }
}

// Save cart state on changes
document.addEventListener('change', autoSaveCart);
document.addEventListener('click', (e) => {
    if (e.target.closest('.quantity-btn') || e.target.closest('.remove-btn')) {
        setTimeout(autoSaveCart, 100);
    }
});

// Load cart state on page load
document.addEventListener('DOMContentLoaded', loadCartState);
