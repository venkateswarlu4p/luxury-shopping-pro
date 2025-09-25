// Products Page JavaScript

document.addEventListener('DOMContentLoaded', function() {
    initFilters();
    initViewToggle();
    initSorting();
    initColorFilters();
    initPriceRange();
    initProductInteractions();
});

// Initialize filters functionality
function initFilters() {
    const applyFiltersBtn = document.getElementById('apply-filters');
    const clearFiltersBtn = document.getElementById('clear-filters');
    
    if (applyFiltersBtn) {
        applyFiltersBtn.addEventListener('click', applyFilters);
    }
    
    if (clearFiltersBtn) {
        clearFiltersBtn.addEventListener('click', clearAllFilters);
    }
    
    // Auto-apply filters on change
    const filterInputs = document.querySelectorAll('.filters-sidebar input, .filters-sidebar select');
    filterInputs.forEach(input => {
        input.addEventListener('change', () => {
            // Debounce the filter application
            clearTimeout(window.filterTimeout);
            window.filterTimeout = setTimeout(applyFilters, 500);
        });
    });
}

// Apply filters
function applyFilters() {
    const form = document.querySelector('.filters-sidebar');
    const formData = new FormData(form);
    const params = new URLSearchParams();
    
    // Add all form data to URL parameters
    for (let [key, value] of formData.entries()) {
        if (value && value.trim() !== '') {
            params.append(key, value);
        }
    }
    
    // Add selected colors
    const selectedColors = document.querySelectorAll('.color-option.selected');
    if (selectedColors.length > 0) {
        const colors = Array.from(selectedColors).map(el => el.dataset.color);
        params.append('color', colors.join(','));
    }
    
    // Redirect with new parameters
    const newUrl = `/products?${params.toString()}`;
    window.location.href = newUrl;
}

// Clear all filters
function clearAllFilters() {
    // Clear form inputs
    const form = document.querySelector('.filters-sidebar');
    const inputs = form.querySelectorAll('input, select');
    inputs.forEach(input => {
        if (input.type === 'radio' || input.type === 'checkbox') {
            input.checked = false;
        } else {
            input.value = '';
        }
    });
    
    // Clear selected colors
    const selectedColors = document.querySelectorAll('.color-option.selected');
    selectedColors.forEach(el => el.classList.remove('selected'));
    
    // Reset price range
    const priceMin = document.querySelector('.price-min');
    const priceMax = document.querySelector('.price-max');
    if (priceMin) priceMin.value = 0;
    if (priceMax) priceMax.value = 5000;
    
    // Redirect to clean products page
    window.location.href = '/products';
}

// Initialize view toggle (grid/list)
function initViewToggle() {
    const viewBtns = document.querySelectorAll('.view-btn');
    const productsGrid = document.getElementById('products-grid');
    
    viewBtns.forEach(btn => {
        btn.addEventListener('click', () => {
            // Remove active class from all buttons
            viewBtns.forEach(b => b.classList.remove('active'));
            // Add active class to clicked button
            btn.classList.add('active');
            
            // Toggle grid/list view
            const view = btn.dataset.view;
            if (view === 'list') {
                productsGrid.classList.add('list-view');
            } else {
                productsGrid.classList.remove('list-view');
            }
            
            // Save preference to localStorage
            localStorage.setItem('productView', view);
        });
    });
    
    // Load saved view preference
    const savedView = localStorage.getItem('productView');
    if (savedView) {
        const btn = document.querySelector(`[data-view="${savedView}"]`);
        if (btn) {
            btn.click();
        }
    }
}

// Initialize sorting
function initSorting() {
    const sortSelect = document.getElementById('sort-select');
    
    if (sortSelect) {
        sortSelect.addEventListener('change', () => {
            const sortValue = sortSelect.value;
            const currentUrl = new URL(window.location);
            currentUrl.searchParams.set('sort', sortValue);
            window.location.href = currentUrl.toString();
        });
        
        // Set current sort value
        const urlParams = new URLSearchParams(window.location.search);
        const currentSort = urlParams.get('sort');
        if (currentSort) {
            sortSelect.value = currentSort;
        }
    }
}

// Initialize color filters
function initColorFilters() {
    const colorOptions = document.querySelectorAll('.color-option');
    
    colorOptions.forEach(option => {
        option.addEventListener('click', () => {
            option.classList.toggle('selected');
        });
    });
    
    // Load selected colors from URL
    const urlParams = new URLSearchParams(window.location.search);
    const selectedColors = urlParams.get('color');
    if (selectedColors) {
        const colors = selectedColors.split(',');
        colors.forEach(color => {
            const option = document.querySelector(`[data-color="${color}"]`);
            if (option) {
                option.classList.add('selected');
            }
        });
    }
}

// Initialize price range slider
function initPriceRange() {
    const priceMin = document.querySelector('.price-min');
    const priceMax = document.querySelector('.price-max');
    const minInput = document.querySelector('input[name="minPrice"]');
    const maxInput = document.querySelector('input[name="maxPrice"]');
    
    if (priceMin && priceMax) {
        // Set initial values from URL
        const urlParams = new URLSearchParams(window.location.search);
        const minPrice = urlParams.get('minPrice');
        const maxPrice = urlParams.get('maxPrice');
        
        if (minPrice) {
            priceMin.value = minPrice;
            if (minInput) minInput.value = minPrice;
        }
        if (maxPrice) {
            priceMax.value = maxPrice;
            if (maxInput) maxInput.value = maxPrice;
        }
        
        // Update inputs when sliders change
        priceMin.addEventListener('input', () => {
            if (minInput) minInput.value = priceMin.value;
        });
        
        priceMax.addEventListener('input', () => {
            if (maxInput) maxInput.value = priceMax.value;
        });
        
        // Update sliders when inputs change
        if (minInput) {
            minInput.addEventListener('input', () => {
                priceMin.value = minInput.value;
            });
        }
        
        if (maxInput) {
            maxInput.addEventListener('input', () => {
                priceMax.value = maxInput.value;
            });
        }
    }
}

// Initialize product interactions
function initProductInteractions() {
    // Add to cart with quantity selection
    document.addEventListener('click', async (e) => {
        if (e.target.closest('.add-to-cart-btn')) {
            e.preventDefault();
            const button = e.target.closest('.add-to-cart-btn');
            const productId = button.dataset.productId;
            
            if (productId) {
                // Show quantity selector
                const quantity = await showQuantitySelector();
                if (quantity > 0) {
                    await addToCart(productId, quantity);
                    showNotification('Product added to cart!', 'success');
                    updateCartCount();
                }
            }
        }
    });
}

// Show quantity selector modal
function showQuantitySelector() {
    return new Promise((resolve) => {
        // Create modal
        const modal = document.createElement('div');
        modal.className = 'quantity-modal';
        modal.innerHTML = `
            <div class="quantity-modal-content">
                <h3>Select Quantity</h3>
                <div class="quantity-selector">
                    <button class="quantity-btn" id="quantity-minus">-</button>
                    <input type="number" id="quantity-input" value="1" min="1" max="10">
                    <button class="quantity-btn" id="quantity-plus">+</button>
                </div>
                <div class="quantity-actions">
                    <button class="btn btn-secondary" id="quantity-cancel">Cancel</button>
                    <button class="btn btn-primary" id="quantity-confirm">Add to Cart</button>
                </div>
            </div>
        `;
        
        // Add styles
        modal.style.cssText = `
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.5);
            display: flex;
            align-items: center;
            justify-content: center;
            z-index: 10000;
        `;
        
        const content = modal.querySelector('.quantity-modal-content');
        content.style.cssText = `
            background: white;
            padding: 2rem;
            border-radius: 15px;
            text-align: center;
            max-width: 300px;
            width: 90%;
        `;
        
        // Add to DOM
        document.body.appendChild(modal);
        
        // Get elements
        const quantityInput = modal.querySelector('#quantity-input');
        const minusBtn = modal.querySelector('#quantity-minus');
        const plusBtn = modal.querySelector('#quantity-plus');
        const cancelBtn = modal.querySelector('#quantity-cancel');
        const confirmBtn = modal.querySelector('#quantity-confirm');
        
        // Quantity controls
        minusBtn.addEventListener('click', () => {
            const current = parseInt(quantityInput.value);
            if (current > 1) {
                quantityInput.value = current - 1;
            }
        });
        
        plusBtn.addEventListener('click', () => {
            const current = parseInt(quantityInput.value);
            if (current < 10) {
                quantityInput.value = current + 1;
            }
        });
        
        // Event listeners
        cancelBtn.addEventListener('click', () => {
            document.body.removeChild(modal);
            resolve(0);
        });
        
        confirmBtn.addEventListener('click', () => {
            const quantity = parseInt(quantityInput.value);
            document.body.removeChild(modal);
            resolve(quantity);
        });
        
        // Close on backdrop click
        modal.addEventListener('click', (e) => {
            if (e.target === modal) {
                document.body.removeChild(modal);
                resolve(0);
            }
        });
        
        // Close on escape key
        const handleEscape = (e) => {
            if (e.key === 'Escape') {
                document.body.removeChild(modal);
                document.removeEventListener('keydown', handleEscape);
                resolve(0);
            }
        };
        document.addEventListener('keydown', handleEscape);
    });
}

// Product quick view modal
function showProductQuickView(productId) {
    // This would typically fetch product details and show a modal
    // For now, redirect to product detail page
    window.location.href = `/product/${productId}`;
}

// Infinite scroll for products (if needed)
function initInfiniteScroll() {
    const productsGrid = document.getElementById('products-grid');
    if (!productsGrid) return;
    
    let loading = false;
    let page = 1;
    const totalPages = parseInt(document.querySelector('[data-total-pages]')?.dataset.totalPages || '1');
    
    window.addEventListener('scroll', () => {
        if (loading || page >= totalPages) return;
        
        const { scrollTop, scrollHeight, clientHeight } = document.documentElement;
        
        if (scrollTop + clientHeight >= scrollHeight - 1000) {
            loading = true;
            loadMoreProducts(page + 1);
        }
    });
    
    async function loadMoreProducts(nextPage) {
        try {
            const currentUrl = new URL(window.location);
            currentUrl.searchParams.set('page', nextPage);
            
            const response = await fetch(currentUrl.toString());
            const html = await response.text();
            
            // Parse the response and extract products
            const parser = new DOMParser();
            const doc = parser.parseFromString(html, 'text/html');
            const newProducts = doc.querySelectorAll('.product-card');
            
            // Append new products to grid
            newProducts.forEach(product => {
                productsGrid.appendChild(product);
            });
            
            page = nextPage;
            loading = false;
        } catch (error) {
            console.error('Error loading more products:', error);
            loading = false;
        }
    }
}

// Product comparison functionality
function initProductComparison() {
    const compareBtn = document.querySelector('.compare-btn');
    if (!compareBtn) return;
    
    let comparedProducts = JSON.parse(localStorage.getItem('comparedProducts') || '[]');
    
    // Update compare button state
    function updateCompareButton() {
        const productId = compareBtn.dataset.productId;
        const isCompared = comparedProducts.includes(productId);
        
        compareBtn.classList.toggle('active', isCompared);
        compareBtn.innerHTML = isCompared ? 
            '<i class="fas fa-check"></i> Added to Compare' : 
            '<i class="fas fa-balance-scale"></i> Compare';
    }
    
    // Toggle product comparison
    compareBtn.addEventListener('click', () => {
        const productId = compareBtn.dataset.productId;
        const index = comparedProducts.indexOf(productId);
        
        if (index > -1) {
            comparedProducts.splice(index, 1);
        } else {
            if (comparedProducts.length >= 4) {
                showNotification('Maximum 4 products can be compared', 'warning');
                return;
            }
            comparedProducts.push(productId);
        }
        
        localStorage.setItem('comparedProducts', JSON.stringify(comparedProducts));
        updateCompareButton();
        
        const action = index > -1 ? 'removed from' : 'added to';
        showNotification(`Product ${action} comparison`, 'info');
    });
    
    updateCompareButton();
}

// Product wishlist functionality
function initWishlist() {
    const wishlistBtns = document.querySelectorAll('.wishlist-btn');
    
    wishlistBtns.forEach(btn => {
        const productId = btn.dataset.productId;
        const isWishlisted = localStorage.getItem(`wishlist_${productId}`) === 'true';
        
        if (isWishlisted) {
            btn.querySelector('i').classList.remove('far');
            btn.querySelector('i').classList.add('fas');
            btn.style.color = '#ff6b6b';
        }
        
        btn.addEventListener('click', () => {
            const icon = btn.querySelector('i');
            const isCurrentlyWishlisted = icon.classList.contains('fas');
            
            if (isCurrentlyWishlisted) {
                icon.classList.remove('fas');
                icon.classList.add('far');
                btn.style.color = '';
                localStorage.removeItem(`wishlist_${productId}`);
                showNotification('Removed from wishlist', 'info');
            } else {
                icon.classList.remove('far');
                icon.classList.add('fas');
                btn.style.color = '#ff6b6b';
                localStorage.setItem(`wishlist_${productId}`, 'true');
                showNotification('Added to wishlist', 'success');
            }
        });
    });
}

// Initialize all product page features
document.addEventListener('DOMContentLoaded', function() {
    initWishlist();
    initProductComparison();
    initInfiniteScroll();
});
