// toast.js
(function () {
    function createToastContainer() {
        if (!document.getElementById('toastContainer')) {
            const container = document.createElement('div');
            container.className = 'toast-container';
            container.id = 'toastContainer';
            document.body.appendChild(container);
        }
    }

    window.showToast = function (message, type = 'success') {
        createToastContainer();

        const container = document.getElementById('toastContainer');
        const toast = document.createElement('div');
        toast.className = `toast ${type}`;
        toast.textContent = message;
        container.appendChild(toast);

        setTimeout(() => {
            toast.classList.add('hide');
        }, 2800);

        setTimeout(() => {
            toast.remove();
        }, 3500);
    };
})();
