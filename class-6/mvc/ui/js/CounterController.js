class CounterController {
    constructor(model) {
        this.model = model;
        this.incrementButton = document.getElementById('incrementBtn');
        if (this.incrementButton) {
            this.incrementButton.addEventListener('click', this.incrementCounter);
        } else {
            console.log("Warning: No element with ID 'incrementBtn' found.");
        }
    }

    incrementCounter = () => {
        this.model.increment();
    }
}
