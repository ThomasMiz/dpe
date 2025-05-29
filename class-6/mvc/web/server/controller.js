const express = require('express');
const UserData = require('./model');
const UserResponseModel = require('./responseModel');
const UserPresenter = require('./presenter');

const router = express.Router();
const userData = new UserData();
const presenter = new UserPresenter();

router.get('/user/:id', (req, res) => {
    const userId = parseInt(req.params.id);
    if (isNaN(userId)) {
        return res.status(400).send('Invalid user ID');
    }

    const user = userData.getUser(userId);
    if (user) {
        const responseModel = new UserResponseModel(user);
        const viewModel = presenter.presentUser(responseModel);
        res.json(viewModel);
    } else {
        res.status(404).send('User not found');
    }
});

module.exports = router;
