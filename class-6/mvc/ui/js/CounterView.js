class CounterView {
    constructor(model) {
        this.model = model;
        this.updateView = this.updateView.bind(this); // Bind the updateView method
        model.addListener(this.updateView);
        this.displayElement = document.getElementById('counter');
        this.render();
    }

    updateView(count) {
        this.render();
    }

    render() {
        this.displayElement.textContent = `Counter: ${this.model.getCount()}`;
    }
}
