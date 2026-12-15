    package br.com.erudio.service;

    import org.springframework.ai.image.ImagePrompt;
    import org.springframework.ai.image.ImageResponse;
    import org.springframework.ai.openai.OpenAiImageModel;
    import org.springframework.ai.openai.OpenAiImageOptions;
    import org.springframework.stereotype.Service;

    @Service
    public class ImageService {
        private final OpenAiImageModel imageModel;

        public ImageService(OpenAiImageModel imageModel) {
            this.imageModel = imageModel;
        }
        public ImageResponse generateImage(String prompt,
                                           String quality,
                                           Integer n,
                                           Integer height,
                                           Integer width){
            //ImageResponse imagemResponse = imagemModel.call(new ImagePrompt(prompt));
            ImageResponse imageResponse = imageModel.call(
                    new ImagePrompt(prompt,
                            OpenAiImageOptions.builder()
                                    .quality(quality)
                                    .n(n)
                                    .height(height)
                                    .width(width).build())

            );
            return imageResponse;

            /**
                 ImageResponse imageResponse = imageModel.call(
                        new ImagePrompt("A light cream colored mini golden doodle",
                                OpenAiImageOptions.builder()
                                        .quality("hd")
                                        .n(4)
                                        .height(1024)
                                        .width(1024).build())
                        */


        }
    }
