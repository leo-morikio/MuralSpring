// PostarController.java
package com.github.leo_morikio.springmural2026.Controller;

import com.github.leo_morikio.springmural2026.DTOs.SendMessageForm;
import com.github.leo_morikio.springmural2026.Model.Message;
import com.github.leo_morikio.springmural2026.Repositories.MessageRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PostarController {

    private static final Logger logger = LoggerFactory.getLogger(PostarController.class);

    private final MessageRepository messageRepository;
    private final MessageSource messageSource;

    public PostarController(MessageRepository messageRepository, MessageSource messageSource) {
        this.messageRepository = messageRepository;
        this.messageSource = messageSource;
    }

    @GetMapping("/postar")
    public String get(Model model) {
        logger.info("Get /postar");
        model.addAttribute("sendMessageForm", new SendMessageForm());
        return "postar";
    }

    @PostMapping("/postar")
    public String post(
            @Valid @ModelAttribute SendMessageForm sendMessageForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        logger.info("Post /postar - {}", sendMessageForm);

        if (!sendMessageForm.getFrom().trim().equals("") &&
                sendMessageForm.getFrom().equals(sendMessageForm.getTo())) {
            logger.info("From and to equals");
            var msg = messageSource.getMessage("postar.erro.from-to-iguais", null, LocaleContextHolder.getLocale());
            bindingResult.reject("FromAndToSame", msg);
        }

        if (bindingResult.hasErrors()) {
            return "postar";
        }

        var message = new Message();
        message.setFrom(sendMessageForm.getFrom());
        message.setTo(sendMessageForm.getTo());
        message.setMessage(sendMessageForm.getMessage());
        messageRepository.save(message);

        var successMsg = messageSource.getMessage("postar.sucesso", null, LocaleContextHolder.getLocale());
        redirectAttributes.addFlashAttribute("success", successMsg);
        return "redirect:/mensagens";
    }
}