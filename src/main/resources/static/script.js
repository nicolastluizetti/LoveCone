const orderForm = document.getElementById('orderForm');
const whatsappNumber = '5511971830218';
const dateInput = document.getElementById('date');
const streetInput = document.getElementById('street');
const cepInput = document.getElementById('cep');
const numberInput = document.getElementById('number');
const complementInput = document.getElementById('complement');
const districtInput = document.getElementById('district');
const cityInput = document.getElementById('city');
const stateInput = document.getElementById('state');
const deliveryOptionInputs = document.querySelectorAll('input[name="deliveryOption"]');
const productTotalSpan = document.getElementById('productTotal');
const orderTotalSpan = document.getElementById('orderTotal');
const productCheckboxes = document.querySelectorAll('input[name="products"]');
const flavorSelects = document.querySelectorAll('.flavor-select');
const quantityInputs = document.querySelectorAll('.quantity-input');
const quantityFields = document.querySelectorAll('.quantity-field');

function initAutocomplete() {
    if (!window.google?.maps?.places || !streetInput) return;
    const addressAutocomplete = new google.maps.places.Autocomplete(streetInput, {
        types: ['address'],
        componentRestrictions: { country: 'br' }
    });
    addressAutocomplete.addListener('place_changed', () => {
        const place = addressAutocomplete.getPlace();
        if (place.formatted_address) {
            streetInput.value = place.formatted_address;
            updateOrderTotals();
        }
    });
}

function getCustomerAddress() {
    const street = streetInput.value.trim();
    const number = numberInput.value.trim();
    const complement = complementInput.value.trim();
    const district = districtInput.value.trim();
    const city = cityInput.value.trim();
    const state = stateInput.value.trim();
    const cep = cepInput.value.trim();

    return `${street}${number ? `, ${number}` : ''}${complement ? `, ${complement}` : ''}${district ? `, ${district}` : ''}${city ? `, ${city}` : ''}${state ? ` - ${state}` : ''}${cep ? `, CEP ${cep}` : ''}`.trim();
}

function isDeliverySelected() {
    return Array.from(deliveryOptionInputs).some(i => i.checked && i.value === 'delivery');
}

function formatCurrency(value) {
    return value.toFixed(2).replace('.', ',');
}

function getProductTotalValue() {
    return Array.from(productCheckboxes)
        .filter(cb => cb.checked)
        .reduce((sum, cb) => {
            const productName = cb.value;
            const qtyInput = document.querySelector(`.quantity-input[data-product="${productName}"]`);
            const flavorSelect = document.querySelector(`.flavor-select[data-product="${productName}"]`);
            const qty = parseInt(qtyInput?.value, 10) || 1;
            const price = parseFloat(flavorSelect?.selectedOptions[0]?.getAttribute('data-price')) || 0;
            return sum + price * qty;
        }, 0);
}

function updateOrderTotals() {
    const productTotal = getProductTotalValue();
    productTotalSpan.textContent = formatCurrency(productTotal);
    orderTotalSpan.textContent = formatCurrency(productTotal);
}

function calculatePrice(productName) {
    const flavorSelect = document.querySelector(`.flavor-select[data-product="${productName}"]`);
    const qtyInput = document.querySelector(`.quantity-input[data-product="${productName}"]`);
    const priceDisplay = document.querySelector(`.price-display[data-product="${productName}"]`);
    if (!flavorSelect || !qtyInput || !priceDisplay) return;
    const pricePerUnit = parseFloat(flavorSelect.options[flavorSelect.selectedIndex].getAttribute('data-price')) || 0;
    const qty = parseInt(qtyInput.value, 10) || 1;
    const total = pricePerUnit * qty;
    priceDisplay.innerHTML = `Preço: <strong>R$ ${total.toFixed(2).replace('.', ',')}</strong>`;
}

// Date limits
if (dateInput) {
    const today = new Date();
    const min = new Date(today); min.setDate(today.getDate() + 7);
    const max = new Date(today); max.setMonth(today.getMonth() + 3);
    const fmt = d => `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`;
    dateInput.min = fmt(min);
    dateInput.max = fmt(max);
}

productCheckboxes.forEach(cb => {
    cb.addEventListener('change', () => {
        const productName = cb.getAttribute('data-product');
        const field = document.querySelector(`.quantity-field[data-for="${productName}"]`);
        if (field) field.style.display = cb.checked ? 'block' : 'none';
        if (cb.checked) calculatePrice(productName);
        updateOrderTotals();
    });
});

flavorSelects.forEach(select => {
    select.addEventListener('change', () => {
        const p = select.getAttribute('data-product');
        calculatePrice(p);
        updateOrderTotals();
    });
});

quantityInputs.forEach(input => {
    input.addEventListener('input', () => {
        const p = input.getAttribute('data-product');
        calculatePrice(p);
        updateOrderTotals();
    });
});

orderForm?.addEventListener('submit', (event) => {
    event.preventDefault();
    const name = document.getElementById('name').value.trim();
    const fullAddress = getCustomerAddress();
    const deliveryOption = isDeliverySelected() ? 'Entrega' : 'Retirada';
    updateOrderTotals();
    const productTotal = productTotalSpan.textContent;

    const selectedItems = Array.from(productCheckboxes)
        .filter(cb => cb.checked)
        .map(cb => {
            const productName = cb.value;
            const qty = document.querySelector(`.quantity-input[data-product="${productName}"]`)?.value || '1';
            const flavor = document.querySelector(`.flavor-select[data-product="${productName}"]`)?.value || 'Sem sabor especificado';
            const price = document.querySelector(`.flavor-select[data-product="${productName}"]`)?.selectedOptions[0]?.getAttribute('data-price') || '0.00';
            const total = (parseFloat(price) * parseInt(qty,10)).toFixed(2).replace('.', ',');
            return `${productName}\n  - Sabor: ${flavor}\n  - Quantidade: ${qty}\n  - Preço Total: R$ ${total}`;
        });

    const productsText = selectedItems.length ? selectedItems.join('\n\n') : 'Nenhum produto selecionado';
    const date = dateInput.value;
    const message = document.getElementById('message').value.trim() || 'Nenhuma mensagem adicional.';

    const messageText = `Olá! Gostaria de solicitar um orçamento.\n\nNome: ${name}\nEndereço: ${fullAddress}\nOpção: ${deliveryOption}\nTotal dos produtos: R$ ${productTotal}\n\nItens selecionados:\n${productsText}\n\nData desejada: ${date}\nMensagem: ${message}`;
    const whatsappUrl = `https://wa.me/${whatsappNumber}?text=${encodeURIComponent(messageText)}`;
    window.open(whatsappUrl, '_blank', 'noopener,noreferrer');
});

// Contact form handler (kept)
const contactForm = document.getElementById('contactForm');
contactForm?.addEventListener('submit', function (e) {
    e.preventDefault();
    const name = document.getElementById('name').value.trim();
    const email = document.getElementById('email').value.trim();
    const subject = document.getElementById('subject').value.trim();
    const message = document.getElementById('message').value.trim();
    const messageText = `Olá! Recebi uma mensagem de contato.\n\n*Dados do Contato:*\nNome: ${name}\nEmail: ${email}\n\n*Assunto:* ${subject}\n\n*Mensagem:*\n${message}`;
    const whatsappUrl = `https://wa.me/${whatsappNumber}?text=${encodeURIComponent(messageText)}`;
    window.open(whatsappUrl, '_blank', 'noopener,noreferrer');
});

// CEP helpers (ViaCEP)
function mascaraCEP(e) {
    let v = e.target.value.replace(/\D/g, '');
    if (v.length > 5) v = v.substring(0,5) + '-' + v.substring(5,8);
    e.target.value = v;
}

async function consultarCEP() {
    const valor = cepInput.value.replace(/\D/g, '');
    if (valor.length !== 8) return;
    try {
        const resp = await fetch(`https://viacep.com.br/ws/${valor}/json/`);
        const json = await resp.json();
        if (json.erro) {
            alert('CEP não encontrado.');
            return;
        }
        streetInput.value = json.logradouro || '';
        districtInput.value = json.bairro || '';
        cityInput.value = json.localidade || '';
    } catch (e) {
        console.error('Erro ao consultar CEP:', e);
    }
}

// Controle de vídeo introdução
const videoIntro = document.getElementById('videoIntro');
const introVideo = document.querySelector('.intro-video');
const btnContinue = document.getElementById('btnContinue');

if (videoIntro && introVideo) {
    // Função para esconder o vídeo e mostrar o botão
    function hideVideoAndShowButton() {
        videoIntro.classList.add('hide-video');
        if (btnContinue) {
            btnContinue.style.display = 'block';
        }
        setTimeout(() => {
            videoIntro.style.display = 'none';
            // Scroll automático para o conteúdo principal
            if (btnContinue && btnContinue.style.display === 'block') {
                window.scrollTo({ top: 0, behavior: 'smooth' });
            }
        }, 600);
    }

    // Remover o vídeo quando terminar
    introVideo.addEventListener('ended', () => {
        hideVideoAndShowButton();
    });

    // Remover o vídeo ao clicar no overlay
    document.querySelector('.video-overlay')?.addEventListener('click', () => {
        hideVideoAndShowButton();
    });

    // Remover o vídeo após 60 segundos (caso não termine)
    setTimeout(() => {
        if (videoIntro.style.display !== 'none') {
            hideVideoAndShowButton();
        }
    }, 60000);

    // Evento do botão de continuar
    if (btnContinue) {
        btnContinue.addEventListener('click', () => {
            videoIntro.classList.add('hide-video');
            setTimeout(() => {
                videoIntro.style.display = 'none';
                btnContinue.style.display = 'none';
                window.scrollTo({ top: document.querySelector('main').offsetTop, behavior: 'smooth' });
            }, 300);
        });
    }
}
        stateInput.value = json.uf || '';
        updateOrderTotals();
    } catch {
        alert('Erro ao consultar o CEP.');
    }
}

cepInput?.addEventListener('input', mascaraCEP);
cepInput?.addEventListener('blur', consultarCEP);
numberInput?.addEventListener('blur', updateOrderTotals);
streetInput?.addEventListener('blur', updateOrderTotals);
cityInput?.addEventListener('blur', updateOrderTotals);
stateInput?.addEventListener('blur', updateOrderTotals);

// click sound
const clickSound = new Audio('assets/click.mp3');
clickSound.preload = 'auto'; clickSound.volume = 0.35;
function playClickSound(){ clickSound.currentTime=0; clickSound.play().catch(()=>{}); }
document.addEventListener('click', (event)=>{ const control = event.target.closest('button, a'); if (control && !control.disabled) playClickSound(); });

updateOrderTotals();
// init autocomplete if API loaded


